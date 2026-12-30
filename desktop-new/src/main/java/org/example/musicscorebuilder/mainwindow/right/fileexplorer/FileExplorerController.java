package org.example.musicscorebuilder.mainwindow.right.fileexplorer;

import javafx.scene.control.TreeItem;
import javafx.stage.DirectoryChooser;
import javafx.stage.Window;
import org.example.musicscorebuilder.EditorContext;
import org.example.musicscorebuilder.PreferencesService;
import org.example.musicscorebuilder.components.dialog.DialogFactory;
import org.example.musicscorebuilder.mainwindow.right.fileexplorer.service.FileExplorerClipboard;
import org.example.musicscorebuilder.mainwindow.right.fileexplorer.service.FileSystemOperations;
import org.example.musicscorebuilder.mainwindow.right.fileexplorer.service.SystemPropertiesLauncher;
import org.example.musicscorebuilder.mainwindow.right.fileexplorer.tree.LazyFileTreeItem;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;

public class FileExplorerController {
    private final FileExplorerView view;
    private final EditorContext context;
    private final FileExplorerClipboard clipboard = new FileExplorerClipboard();
    private Path currentDirectory;

    public FileExplorerController(FileExplorerView view, EditorContext context) {
        this.view = view;
        this.context = context;

        bindEvents();
        PreferencesService.getSongbookDirectory().ifPresent(this::loadDirectory);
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
        view.setOnFileDoubleClick(path -> {
            System.out.println("Otwieram plik: " + path);
        });
    }

    private void openFolderDialog() {
        DirectoryChooser chooser = new DirectoryChooser();
        chooser.setTitle("Wybierz folder śpiewnika");

        if (currentDirectory != null && Files.isDirectory(currentDirectory)) {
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

        TreeItem<Path> rootItem = new LazyFileTreeItem(this.currentDirectory);
        rootItem.setExpanded(true);
        view.setRootItem(rootItem);
    }

    private void refreshCurrentDirectory() {
        refreshCurrentDirectory(view.getSelectedPath().orElse(null));
    }

    private void refreshCurrentDirectory(Path pathToSelect) {
        if (currentDirectory == null || !Files.isDirectory(currentDirectory)) {
            return;
        }

        Set<Path> expandedPaths = view.getExpandedPaths();
        if (pathToSelect != null && pathToSelect.getParent() != null) {
            expandedPaths.add(pathToSelect.getParent());
        }

        TreeItem<Path> rootItem = new LazyFileTreeItem(this.currentDirectory);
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
            Path newFolder = parentDir.resolve(name);
            try {
                Files.createDirectory(newFolder);
                refreshCurrentDirectory(newFolder);
            } catch (IOException e) {
                DialogFactory.showError(getOwnerWindow(), "Nie udało się utworzyć folderu", e.getMessage());
            }
        });
    }

    private void createNewFile() {
        Path parentDir = resolveTargetDirectory();
        if (parentDir == null) return;

        DialogFactory.showInput(
                getOwnerWindow(),
                "Nowa pieśń",
                "Utwórz nową pieśń",
                "Podaj nazwę pliku:",
                "np. nowa_piesn.txt",
                "Utwórz"
        ).ifPresent(name -> {
            Path newFile = parentDir.resolve(name);
            try {
                Files.createFile(newFile);
                refreshCurrentDirectory(newFile);
            } catch (IOException e) {
                DialogFactory.showError(getOwnerWindow(), "Nie udało się utworzyć pliku", e.getMessage());
            }
        });
    }

    private void renameSelected() {
        List<Path> selected = getActionableSelectedPaths();
        if (selected.size() != 1) {
            return;
        }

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
            String trimmed = newName.trim();
            if (trimmed.isEmpty() || trimmed.equals(currentName)) {
                return;
            }

            Path destination = target.resolveSibling(trimmed);
            if (Files.exists(destination)) {
                DialogFactory.showError(
                        getOwnerWindow(),
                        "Nie udało się zmienić nazwy",
                        "Element o nazwie „" + trimmed + "” już istnieje."
                );
                return;
            }

            try {
                Files.move(target, destination);
                refreshCurrentDirectory(destination);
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
            try {
                for (Path target : targets) {
                    if (Files.exists(target)) {
                        FileSystemOperations.deleteRecursively(target);
                    }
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
                if (!Files.exists(source)) continue;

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
                if (!Files.exists(source) || source.equals(currentDirectory)) continue;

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
        if (currentDirectory == null) {
            return null;
        }
        return view.getSelectedPath()
                .map(path -> Files.isDirectory(path) ? path : path.getParent())
                .orElse(currentDirectory);
    }

    private Window getOwnerWindow() {
        return view.getScene() != null ? view.getScene().getWindow() : null;
    }

    public Path getCurrentDirectory() {
        return currentDirectory;
    }
}