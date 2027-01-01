package org.example.musicscorebuilder;

import org.example.musicscorebuilder.history.HistoryManager;
import org.example.musicscorebuilder.history.UndoableCommand;
import org.example.musicscorebuilder.layout.ScoreModeLayout;
import org.example.musicscorebuilder.music.Score;
import org.example.musicscorebuilder.music.ScoreMode;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class EditorContext {
    private Score score;
    private ScoreMode activeMode;
    private ScoreModeLayout currentLayout;

    private final Set<String> selectedIds = new HashSet<>();
    private final HistoryManager history = new HistoryManager();
    private boolean isDirty;

    public Score getScore() {
        return score;
    }

    public void setScore(Score score) {
        this.score = score;
        this.selectedIds.clear();
        this.history.clear();
        this.isDirty = true;
    }

    public ScoreMode getActiveMode() {
        return activeMode;
    }

    public void setActiveMode(ScoreMode activeMode) {
        this.activeMode = activeMode;
    }

    public ScoreModeLayout getCurrentLayout() {
        return currentLayout;
    }

    public void setCurrentLayout(ScoreModeLayout currentLayout) {
        this.currentLayout = currentLayout;
    }

    public Set<String> getSelectedIds() {
        return Collections.unmodifiableSet(selectedIds);
    }

    public void select(String id) {
        if (id != null) {
            selectedIds.add(id);
        }
    }

    public void deselect(String id) {
        selectedIds.remove(id);
    }

    public void clearSelection() {
        selectedIds.clear();
    }

    public HistoryManager getHistory() {
        return history;
    }

    public void executeCommand(UndoableCommand command) {
        history.execute(command);
        isDirty = true;
    }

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