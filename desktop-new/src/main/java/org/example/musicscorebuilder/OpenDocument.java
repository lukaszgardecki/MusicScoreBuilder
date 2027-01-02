package org.example.musicscorebuilder;

import org.example.musicscorebuilder.history.HistoryManager;
import org.example.musicscorebuilder.layout.ScoreModeLayout;
import org.example.musicscorebuilder.mainwindow.center.scorearea.ViewportState;
import org.example.musicscorebuilder.music.Score;
import org.example.musicscorebuilder.music.ScoreMode;

import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;

public class OpenDocument {
    private Path file;
    private Score score;
    private ScoreMode activeMode;
    private ScoreModeLayout currentLayout;
    private ViewportState viewportState;
    private final Set<String> selectedIds = new HashSet<>();
    private final HistoryManager history = new HistoryManager();
    private boolean dirty;
    private int currentDepth = 0;
    private int savedDepth = 0;

    public OpenDocument(Path file, Score score) {
        this.file = file;
        this.score = score;
        this.dirty = false;
    }

    public Path getFile() { return file; }
    public void setFile(Path file) { this.file = file; }

    public Score getScore() { return score; }
    public void setScore(Score score) { this.score = score; }

    public ScoreMode getActiveMode() { return activeMode; }
    public void setActiveMode(ScoreMode activeMode) { this.activeMode = activeMode; }

    public ScoreModeLayout getCurrentLayout() { return currentLayout; }
    public void setCurrentLayout(ScoreModeLayout currentLayout) { this.currentLayout = currentLayout; }

    public ViewportState getViewportState() { return viewportState; }
    public void setViewportState(ViewportState viewportState) { this.viewportState = viewportState; }

    public Set<String> getSelectedIds() { return selectedIds; }
    public HistoryManager getHistory() { return history; }

    public boolean isDirty() { return dirty; }
    public void setDirty(boolean dirty) { this.dirty = dirty; }

    public void recordExecute() {
        currentDepth++;
        dirty = (currentDepth != savedDepth);
    }

    public void recordUndo() {
        currentDepth--;
        dirty = (currentDepth != savedDepth);
    }

    public void recordRedo() {
        currentDepth++;
        dirty = (currentDepth != savedDepth);
    }

    public void markSaved() {
        savedDepth = currentDepth;
        dirty = false;
    }

    public void resetDepth() {
        currentDepth = 0;
        savedDepth = 0;
    }
}