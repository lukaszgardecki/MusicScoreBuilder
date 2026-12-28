package org.example.musicscorebuilder.history;

import java.util.ArrayDeque;
import java.util.Deque;

public class HistoryManager {
    private final Deque<Runnable> undoStack = new ArrayDeque<>();
    private final Deque<Runnable> redoStack = new ArrayDeque<>();

    public boolean canUndo() {
        return !undoStack.isEmpty();
    }

    public boolean canRedo() {
        return !redoStack.isEmpty();
    }

    public void undo() {
        if (canUndo()) {
            Runnable action = undoStack.pop();
            action.run();
            redoStack.push(action);
        }
    }

    public void redo() {
        if (canRedo()) {
            Runnable action = redoStack.pop();
            action.run();
            undoStack.push(action);
        }
    }
}
