package org.example.musicscorebuilder.mainwindow;

import javafx.scene.Scene;
import javafx.scene.control.TextInputControl;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.input.KeyEvent;

public final class ShortcutManager {
    private static final KeyCombination UNDO =
            new KeyCodeCombination(KeyCode.Z, KeyCombination.SHORTCUT_DOWN);
    private static final KeyCombination REDO =
            new KeyCodeCombination(KeyCode.Z, KeyCombination.SHORTCUT_DOWN, KeyCombination.SHIFT_DOWN);

    private final Runnable onUndo;
    private final Runnable onRedo;

    public ShortcutManager(Runnable onUndo, Runnable onRedo) {
        this.onUndo = onUndo;
        this.onRedo = onRedo;
    }

    public void installGlobalShortcuts(Scene scene) {
        scene.addEventFilter(KeyEvent.KEY_PRESSED, this::handleGlobalKeyPressed);
    }

    private void handleGlobalKeyPressed(KeyEvent event) {
        if (event.getTarget() instanceof TextInputControl) {
            return;
        }

        if (REDO.match(event)) {
            onRedo.run();
            event.consume();
        } else if (UNDO.match(event)) {
            onUndo.run();
            event.consume();
        }
    }
}