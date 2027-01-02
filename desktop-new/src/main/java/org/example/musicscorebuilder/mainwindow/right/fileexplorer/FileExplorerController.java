package org.example.musicscorebuilder.mainwindow.right.fileexplorer;

import javafx.scene.control.TreeItem;
import javafx.stage.DirectoryChooser;
import javafx.stage.Window;
import org.example.musicscorebuilder.AppFactory;
import org.example.musicscorebuilder.EditorContext;
import org.example.musicscorebuilder.PreferencesService;
import org.example.musicscorebuilder.components.dialog.DialogFactory;
import org.example.musicscorebuilder.data.ScoreStorage;
import org.example.musicscorebuilder.mainwindow.right.fileexplorer.service.FileExplorerClipboard;
import org.example.musicscorebuilder.mainwindow.right.fileexplorer.service.FileSystemOperations;
import org.example.musicscorebuilder.mainwindow.right.fileexplorer.service.SystemPropertiesLauncher;
import org.example.musicscorebuilder.mainwindow.right.fileexplorer.tree.LazyFileTreeItem;
import org.example.musicscorebuilder.music.Score;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class FileExplorerController {
    private final FileExplorerView view;
    private final EditorContext context;
    private final ScoreStorage scoreStorage = new ScoreStorage();
    private final FileExplorerClipboard clipboard = new FileExplorerClipboard();
    private Path currentDirectory;
    private Consumer<Path> onPathDeleted = p -> {};

    public FileExplorerController(FileExplorerView view, EditorContext context) {
        this.view = view;
        this.context = context;

        bindEvents();
        PreferencesService.getSongbookDirectory().ifPresent(this::loadDirectory);
    }

    public void setOnPathDeleted(Consumer<Path> onPathDeleted) {
        this.onPathDeleted = onPathDeleted != null ? onPathDeleted : p -> {};
    }

    private void bindEvents() {
        view.setOnOpenFolder(this::openFolderDialog);
        view.setOnNewFolder(this::createNewFolder);
        view.setOnNewFile(this::createNewFile);
        view.setOnDelete(this::deleteSelectedItems);
        view.setOnCopy(this::copySelected);
        view.setOnCut(this::cutSelected);
        view.setOnPaste(this::pasteClipboard);
        view.setOnDuplicate(this::duplicateSelected);
        view.setOnRename(this::renameSelected);
        view.setOnProperties(this::showProperties);
        view.setOnEscape(this::clearCutState);
        view.setCanPasteSupplier(() -> !clipboard.isEmpty());
        view.setOnShowCompressedChanged(show -> refreshCurrentDirectory());
        view.setOnMovePaths(this::movePaths);
        view.setOnFileDoubleClick(this::openFile);
    }

    private Predicate<Path> createFileFilter() {
        boolean showCompressed = view.isShowCompressedSelected();
        return path -> ScoreStorage.isScoreFile(path)
                && ScoreStorage.isGzipCompressed(path) == showCompressed;
    }

    private void openFile(Path path) {
        if (context.focusIfOpen(path)) {
            return;
        }
        try {
            Score score = scoreStorage.load(path);
            context.openDocument(path, score);
        } catch (IOException e) {
            DialogFactory.showError(getOwnerWindow(), "Nie udało się otworzyć pliku", e.getMessage());
        }
    }

    private void openFolderDialog() {
        DirectoryChooser chooser = new DirectoryChooser();
        chooser.setTitle("Wybierz folder śpiewnika");

        if (FileSystemOperations.isDirectory(currentDirectory)) {
            chooser.setInitialDirectory(currentDirectory.toFile());
        }

        File selectedDir = chooser.showDialog(getOwnerWindow());
        if (selectedDir != null) {
            loadDirectory(selectedDir.toPath());
        }
    }

    public void loadDirectory(Path directory) {
        this.currentDirectory = directory.toAbsolutePath().normalize();
        PreferencesService.saveSongbookDirectory(this.currentDirectory);
        view.setCurrentDirectory(this.currentDirectory);

        TreeItem<Path> rootItem = new LazyFileTreeItem(this.currentDirectory, createFileFilter());
        rootItem.setExpanded(true);
        view.setRootItem(rootItem);
    }

    public void refreshCurrentDirectory() {
        refreshCurrentDirectory(view.getSelectedPath().orElse(null));
    }

    public void refreshCurrentDirectory(Path pathToSelect) {
        if (!FileSystemOperations.isDirectory(currentDirectory)) {
            return;
        }

        Set<Path> expandedPaths = view.getExpandedPaths();
        if (pathToSelect != null && pathToSelect.getParent() != null) {
            expandedPaths.add(pathToSelect.getParent());
        }

        TreeItem<Path> rootItem = new LazyFileTreeItem(this.currentDirectory, createFileFilter());
        rootItem.setExpanded(true);
        view.setRootItem(rootItem);

        view.restoreExpandedPaths(expandedPaths);
        view.selectPath(pathToSelect);
    }

    private void createNewFolder() {
        Path parentDir = resolveTargetDirectory();
        if (parentDir == null) return;

        DialogFactory.showInput(
                getOwnerWindow(),
                "Nowy folder",
                "Utwórz nowy folder",
                "Podaj nazwę katalogu:",
                "np. Kolędy",
                "Utwórz"
        ).ifPresent(name -> {
            try {
                Path newFolder = FileSystemOperations.createDirectory(parentDir, name);
                refreshCurrentDirectory(newFolder);
            } catch (IOException e) {
                DialogFactory.showError(getOwnerWindow(), "Nie udało się utworzyć folderu", e.getMessage());
            }
        });
    }

    public void createNewFile() {
        Path parentDir = resolveTargetDirectory();
        if (parentDir == null) return;

        DialogFactory.showInput(
                getOwnerWindow(),
                "Nowa pieśń",
                "Utwórz nową pieśń",
                "Podaj nazwę pliku:",
                "np. Nowa Piosenka",
                "Utwórz"
        ).ifPresent(name -> {
            String trimmed = name.trim();
            if (trimmed.isEmpty()) return;

            String fileName = trimmed.toLowerCase().endsWith(ScoreStorage.JSON_EXTENSION)
                    ? trimmed
                    : trimmed + ScoreStorage.JSON_EXTENSION;

            Path newFile = parentDir.resolve(fileName);
            if (FileSystemOperations.exists(newFile)) {
                DialogFactory.showError(
                        getOwnerWindow(),
                        "Nie udało się utworzyć pliku",
                        "Plik o nazwie „" + fileName + "” już istnieje."
                );
                return;
            }

            try {
                String title = fileName.substring(0, fileName.length() - ScoreStorage.JSON_EXTENSION.length());
                Score newScore = AppFactory.createScore(title);

                scoreStorage.save(newScore, newFile, false);
                context.openDocument(newFile, newScore);
                refreshCurrentDirectory(newFile);
            } catch (IOException e) {
                DialogFactory.showError(getOwnerWindow(), "Nie udało się utworzyć pliku", e.getMessage());
            }
        });
    }

    private void renameSelected() {
        List<Path> selected = getActionableSelectedPaths();
        if (selected.size() != 1) return;

        Path target = selected.get(0);
        String currentName = target.getFileName().toString();

        DialogFactory.showInput(
                getOwnerWindow(),
                "Zmiana nazwy",
                "Zmień nazwę",
                "Podaj nową nazwę:",
                currentName,
                currentName,
                "Zmień"
        ).ifPresent(newName -> {
            try {
                Path destination = FileSystemOperations.rename(target, newName);
                if (destination != null) {
                    refreshCurrentDirectory(destination);
                }
            } catch (IOException e) {
                DialogFactory.showError(getOwnerWindow(), "Nie udało się zmienić nazwy", e.getMessage());
            }
        });
    }

    private void showProperties() {
        List<Path> selected = view.getSelectedPaths();
        if (selected.size() == 1) {
            SystemPropertiesLauncher.show(selected.get(0), getOwnerWindow());
        }
    }

    private void deleteSelectedItems() {
        List<Path> targets = getActionableSelectedPaths();
        if (targets.isEmpty()) {
            if (view.getSelectedPath().map(p -> p.equals(currentDirectory)).orElse(false)) {
                DialogFactory.showError(getOwnerWindow(), "Operacja niedozwolona", "Nie można usunąć głównego folderu śpiewnika.");
            }
            return;
        }

        String label = targets.size() == 1
                ? targets.get(0).getFileName().toString()
                : targets.size() + " zaznaczonych elementów";

        if (DialogFactory.showDeleteConfirmation(getOwnerWindow(), label)) {
            Path parentToSelect = targets.get(0).getParent();
            Path currentFile = context.getCurrentFile();
            boolean deletedCurrentFile = false;

            try {
                for (Path target : targets) {
                    if (FileSystemOperations.exists(target)) {
                        if (currentFile != null && currentFile.startsWith(target)) {
                            deletedCurrentFile = true;
                        }
                        FileSystemOperations.deleteRecursively(target);
                        onPathDeleted.accept(target);
                    }
                }

                if (deletedCurrentFile) {
                    context.switchToDocument(null);
                }

                refreshCurrentDirectory(parentToSelect);
            } catch (IOException e) {
                DialogFactory.showError(getOwnerWindow(), "Nie udało się usunąć elementu", e.getMessage());
            }
        }
    }

    private void copySelected() {
        List<Path> selected = getActionableSelectedPaths();
        if (selected.isEmpty()) return;

        clipboard.copy(selected);
        view.setCutPaths(clipboard.getCutPaths());
    }

    private void cutSelected() {
        List<Path> selected = getActionableSelectedPaths();
        if (selected.isEmpty()) return;

        clipboard.cut(selected);
        view.setCutPaths(clipboard.getCutPaths());
    }

    private void clearCutState() {
        if (clipboard.isCut()) {
            clipboard.clear();
            view.setCutPaths(Set.of());
        }
    }

    private void pasteClipboard() {
        if (clipboard.isEmpty()) return;
        Path targetDir = resolveTargetDirectory();
        if (targetDir == null) return;

        Path lastCreated = null;
        try {
            for (Path source : clipboard.getPaths()) {
                if (!FileSystemOperations.exists(source)) continue;

                if (FileSystemOperations.isMovingIntoSelf(source, targetDir)) {
                    DialogFactory.showError(
                            getOwnerWindow(),
                            "Operacja niedozwolona",
                            "Nie można wkleić folderu do samego siebie: " + source.getFileName()
                    );
                    continue;
                }

                lastCreated = clipboard.isCut()
                        ? FileSystemOperations.move(source, targetDir)
                        : FileSystemOperations.copy(source, targetDir);
            }

            if (clipboard.isCut()) {
                clipboard.clear();
                view.setCutPaths(Set.of());
            }

            refreshCurrentDirectory(lastCreated);
        } catch (IOException e) {
            DialogFactory.showError(getOwnerWindow(), "Błąd operacji wklejania", e.getMessage());
        }
    }

    private void duplicateSelected() {
        List<Path> selected = getActionableSelectedPaths();
        if (selected.isEmpty()) return;

        Path lastCreated = null;
        try {
            for (Path source : selected) {
                lastCreated = FileSystemOperations.duplicate(source);
            }
            refreshCurrentDirectory(lastCreated);
        } catch (IOException e) {
            DialogFactory.showError(getOwnerWindow(), "Błąd podczas duplikowania", e.getMessage());
        }
    }

    private void movePaths(List<Path> sources, Path targetDir) {
        if (sources == null || sources.isEmpty() || targetDir == null) return;

        Path lastMoved = null;
        try {
            for (Path source : sources) {
                if (!FileSystemOperations.exists(source) || source.equals(currentDirectory)) continue;

                if (FileSystemOperations.isMovingIntoSelf(source, targetDir)) {
                    DialogFactory.showError(
                            getOwnerWindow(),
                            "Operacja niedozwolona",
                            "Nie można przenieść folderu do samego siebie: " + source.getFileName()
                    );
                    continue;
                }

                lastMoved = FileSystemOperations.move(source, targetDir);
            }

            if (lastMoved != null) {
                refreshCurrentDirectory(lastMoved);
            }
        } catch (IOException e) {
            DialogFactory.showError(getOwnerWindow(), "Błąd przenoszenia", e.getMessage());
        }
    }

    private List<Path> getActionableSelectedPaths() {
        return view.getSelectedPaths().stream()
                .filter(p -> !p.equals(currentDirectory))
                .toList();
    }

    private Path resolveTargetDirectory() {
        return FileSystemOperations.resolveTargetDirectory(
                view.getSelectedPath().orElse(null),
                currentDirectory
        );
    }

    private Window getOwnerWindow() {
        return view.getScene() != null ? view.getScene().getWindow() : null;
    }

    public Path getCurrentDirectory() {
        return currentDirectory;
    }
}