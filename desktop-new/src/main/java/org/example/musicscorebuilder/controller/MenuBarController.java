package org.example.musicscorebuilder.controller;

import org.example.musicscorebuilder.EditorContext;
import org.example.musicscorebuilder.ui.MenuAction;
import org.example.musicscorebuilder.ui.MenuBarView;

public class MenuBarController {
    private MenuBarView view;
    private final EditorContext context;

    public MenuBarController(MenuBarView view, EditorContext context) {
        this.view = view;
        this.context = context;
        this.view.setOnAction(this::handleAction);
        updateUndoRedoState();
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
        System.out.println("Tworzenie nowego pliku.");
    }

    private void handleOpen() {
        System.out.println("Otwórz...");
    }

    private void handleClose() {
        System.out.println("Zamykanie projektu...");
    }

    private void handleSave() {
        System.out.println("Zapisywanie...");
    }

    private void handleSaveAs() {
        System.out.println("Zapisz jako...");
    }

    private void handleSaveCopy() {
        System.out.println("Zapisz kopię...");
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
        System.out.println("Wyjście z programu...");
    }

    private void handleUndo() {
        System.out.println("Cofnij...");
        if (context.canUndo()) {
            context.undo();
            updateUndoRedoState();
        }
    }

    private void handleRedo() {
        System.out.println("Powtórz...");
        if (context.canRedo()) {
            context.redo();
            updateUndoRedoState();
        }
    }
}
