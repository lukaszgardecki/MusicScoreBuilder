package org.example.musicscorebuilder;

import org.example.musicscorebuilder.history.HistoryManager;

public class EditorContext {
    private boolean isDirty;
    private final HistoryManager history = new HistoryManager();

    public boolean isDirty() {
        return isDirty;
    }

    public void setDirty(boolean dirty) {
        this.isDirty = dirty;
    }

    public boolean canUndo() {
        return history.canUndo();
    }

    public boolean canRedo() {
        return history.canRedo();
    }

    public void undo() {
        if (history.canUndo()) {
            history.undo();
            isDirty = true;
        }
    }

    public void redo() {
        if (history.canRedo()) {
            history.redo();
            isDirty = true;
        }
    }
}