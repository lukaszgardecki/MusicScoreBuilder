package org.example.musicscorebuilder;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import org.example.musicscorebuilder.history.HistoryManager;
import org.example.musicscorebuilder.history.UndoableCommand;
import org.example.musicscorebuilder.layout.ScoreModeLayout;
import org.example.musicscorebuilder.music.Score;
import org.example.musicscorebuilder.music.ScoreMode;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class EditorContext {
    private final ObjectProperty<Score> score = new SimpleObjectProperty<>();
    private final ObjectProperty<Path> currentFile = new SimpleObjectProperty<>();

    private ScoreMode activeMode;
    private ScoreModeLayout currentLayout;

    private final Set<String> selectedIds = new HashSet<>();
    private final HistoryManager history = new HistoryManager();
    private final List<Runnable> historyListeners = new ArrayList<>();
    private boolean isDirty;

    public ObjectProperty<Score> scoreProperty() { return score; }
    public ObjectProperty<Path> currentFileProperty() { return currentFile; }

    public Score getScore() { return score.get(); }
    public void setScore(Score score) {
        this.selectedIds.clear();
        this.history.clear();
        this.isDirty = true;
        this.score.set(score);
        notifyHistoryChanged();
    }

    public Path getCurrentFile() { return currentFile.get(); }
    public void setCurrentFile(Path path) { currentFile.set(path); }

    public ScoreMode getActiveMode() { return activeMode; }
    public void setActiveMode(ScoreMode activeMode) { this.activeMode = activeMode; }

    public ScoreModeLayout getCurrentLayout() { return currentLayout; }
    public void setCurrentLayout(ScoreModeLayout currentLayout) { this.currentLayout = currentLayout; }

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

    public void addHistoryListener(Runnable listener) {
        if (listener != null) {
            historyListeners.add(listener);
        }
    }

    private void notifyHistoryChanged() {
        for (Runnable listener : historyListeners) {
            listener.run();
        }
    }

    public void executeCommand(UndoableCommand command) {
        history.execute(command);
        isDirty = true;
        notifyHistoryChanged();
    }

    public boolean isDirty() { return isDirty; }
    public void setDirty(boolean dirty) { this.isDirty = dirty; }

    public boolean canUndo() { return history.canUndo(); }
    public boolean canRedo() { return history.canRedo(); }

    public void undo() {
        if (history.canUndo()) {
            history.undo();
            isDirty = true;
            notifyHistoryChanged();
        }
    }

    public void redo() {
        if (history.canRedo()) {
            history.redo();
            isDirty = true;
            notifyHistoryChanged();
        }
    }
}