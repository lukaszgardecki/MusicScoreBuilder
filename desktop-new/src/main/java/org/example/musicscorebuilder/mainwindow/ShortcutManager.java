package org.example.musicscorebuilder.mainwindow;

import javafx.scene.Scene;
import javafx.scene.control.TextInputControl;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.input.KeyEvent;
import org.example.musicscorebuilder.EditorContext;

public final class ShortcutManager {
    private static final KeyCombination UNDO =
            new KeyCodeCombination(KeyCode.Z, KeyCombination.SHORTCUT_DOWN);
    private static final KeyCombination REDO =
            new KeyCodeCombination(KeyCode.Z, KeyCombination.SHORTCUT_DOWN, KeyCombination.SHIFT_DOWN);

    private final EditorContext context;

    public ShortcutManager(EditorContext context) {
        this.context = context;
    }

    public void installGlobalShortcuts(Scene scene) {
        scene.addEventFilter(KeyEvent.KEY_PRESSED, this::handleGlobalKeyPressed);
    }

    private void handleGlobalKeyPressed(KeyEvent event) {
        if (event.getTarget() instanceof TextInputControl) {
            return;
        }

        if (UNDO.match(event)) {
            context.undo();
            event.consume();
        } else if (REDO.match(event)) {
            context.redo();
            event.consume();
        }
    }
}