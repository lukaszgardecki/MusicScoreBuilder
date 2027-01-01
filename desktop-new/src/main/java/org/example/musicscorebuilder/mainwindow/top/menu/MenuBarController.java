package org.example.musicscorebuilder.mainwindow.top.menu;

import javafx.application.Platform;
import javafx.stage.FileChooser;
import javafx.stage.Window;
import org.example.musicscorebuilder.EditorContext;
import org.example.musicscorebuilder.components.dialog.DialogFactory;
import org.example.musicscorebuilder.data.ScoreStorage;
import org.example.musicscorebuilder.music.Score;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.function.Consumer;

public class MenuBarController {
    private final MenuBarView view;
    private final EditorContext context;
    private final ScoreStorage scoreStorage = new ScoreStorage();
    private Runnable onNewFile = () -> {};
    private Consumer<Path> onFileSaved = path -> {};

    public MenuBarController(MenuBarView view, EditorContext context) {
        this.view = view;
        this.context = context;
        this.view.setOnAction(this::handleAction);
        this.context.addHistoryListener(this::updateUndoRedoState);
        updateUndoRedoState();
    }

    public void setOnNewFile(Runnable onNewFile) {
        this.onNewFile = onNewFile != null ? onNewFile : () -> {};
    }

    public void setOnFileSaved(Consumer<Path> onFileSaved) {
        this.onFileSaved = onFileSaved != null ? onFileSaved : path -> {};
    }

    public void triggerAction(MenuAction action) {
        handleAction(action);
    }

    public void updateUndoRedoState() {
        view.updateUndoRedo(context.canUndo(), context.canRedo());
    }

    private void handleAction(MenuAction action) {
        switch (action) {
            case NEW -> handleNew();
            case OPEN -> handleOpen();
            case CLOSE -> handleClose();
            case SAVE -> handleSave();
            case SAVE_AS -> handleSaveAs();
            case SAVE_COPY -> handleSaveCopy();
            case IMPORT_PDF -> handleImportPDF();
            case EXPORT -> handleExport();
            case PROJECT_PROPERTIES -> handleProjectProperties();
            case PRINT -> handlePrint();
            case EXIT -> handleExit();
            case UNDO -> handleUndo();
            case REDO -> handleRedo();
        }
    }

    private void handleNew() {
        onNewFile.run();
    }

    private void handleOpen() {
        FileChooser chooser = createScoreFileChooser("Otwórz pieśń");
        File file = chooser.showOpenDialog(getOwnerWindow());
        if (file == null) return;

        Path path = file.toPath();
        try {
            Score score = scoreStorage.load(path);
            context.setScore(score);
            context.setCurrentFile(path);
            context.setDirty(false);
        } catch (IOException e) {
            DialogFactory.showError(getOwnerWindow(), "Nie udało się otworzyć pliku", e.getMessage());
        }
    }

    private void handleClose() {
        context.setScore(null);
        context.setCurrentFile(null);
        context.setDirty(false);
    }

    private void handleSave() {
        Score score = context.getScore();
        if (score == null) return;

        Path currentFile = context.getCurrentFile();
        if (currentFile == null) {
            handleSaveAs();
            return;
        }

        saveToPath(score, currentFile, true);
    }

    private void handleSaveAs() {
        Score score = context.getScore();
        if (score == null) return;

        Path target = chooseSavePath("Zapisz jako", score);
        if (target == null) return;

        saveToPath(score, target, true);
    }

    private void handleSaveCopy() {
        Score score = context.getScore();
        if (score == null) return;

        Path target = chooseSavePath("Zapisz kopię", score);
        if (target == null) return;

        saveToPath(score, target, false);
    }

    private void saveToPath(Score score, Path target, boolean updateCurrentFile) {
        try {
            scoreStorage.save(score, target);
            if (updateCurrentFile) {
                context.setCurrentFile(target);
                context.setDirty(false);
            }
            onFileSaved.accept(target);
        } catch (IOException e) {
            DialogFactory.showError(getOwnerWindow(), "Nie udało się zapisać pliku", e.getMessage());
        }
    }

    private Path chooseSavePath(String title, Score score) {
        FileChooser chooser = createScoreFileChooser(title);
        Path currentFile = context.getCurrentFile();
        if (currentFile != null) {
            if (currentFile.getParent() != null) {
                chooser.setInitialDirectory(currentFile.getParent().toFile());
            }
            chooser.setInitialFileName(currentFile.getFileName().toString());
        } else if (score.getTitle() != null && !score.getTitle().isBlank()) {
            chooser.setInitialFileName(score.getTitle().trim() + ScoreStorage.JSON_EXTENSION);
        }

        File file = chooser.showSaveDialog(getOwnerWindow());
        if (file == null) return null;

        Path path = file.toPath();
        String name = path.getFileName().toString().toLowerCase();
        if (!name.endsWith(ScoreStorage.JSON_EXTENSION) && !name.endsWith(ScoreStorage.GZ_EXTENSION)) {
            path = path.resolveSibling(path.getFileName().toString() + ScoreStorage.JSON_EXTENSION);
        }
        return path;
    }

    private FileChooser createScoreFileChooser(String title) {
        FileChooser chooser = new FileChooser();
        chooser.setTitle(title);
        chooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Pliki pieśni (*.json, *.json.gz)", "*.json", "*.json.gz"),
                new FileChooser.ExtensionFilter("JSON (*.json)", "*.json"),
                new FileChooser.ExtensionFilter("Skompresowany JSON (*.json.gz)", "*.json.gz")
        );
        return chooser;
    }

    private void handleImportPDF() {
        System.out.println("Importuj PDF...");
    }

    private void handleExport() {
        System.out.println("Eksportowanie...");
    }

    private void handleProjectProperties() {
        System.out.println("Właściwości projektu...");
    }

    private void handlePrint() {
        System.out.println("Drukowanie...");
    }

    private void handleExit() {
        Platform.exit();
    }

    private void handleUndo() {
        context.undo();
    }

    private void handleRedo() {
        context.redo();
    }

    private Window getOwnerWindow() {
        return view.getScene() != null ? view.getScene().getWindow() : null;
    }
}