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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class EditorContext {
    private final ObjectProperty<Score> score = new SimpleObjectProperty<>();
    private final ObjectProperty<Path> currentFile = new SimpleObjectProperty<>();

    private final Map<Path, OpenDocument> openDocuments = new HashMap<>();
    private OpenDocument activeDocument;
    private final List<Runnable> historyListeners = new ArrayList<>();
    private final HistoryManager emptyHistory = new HistoryManager();

    public ObjectProperty<Score> scoreProperty() { return score; }
    public ObjectProperty<Path> currentFileProperty() { return currentFile; }

    public OpenDocument getActiveDocument() {
        return activeDocument;
    }

    public boolean focusIfOpen(Path path) {
        if (path == null) return false;
        OpenDocument existing = openDocuments.get(path.toAbsolutePath().normalize());
        if (existing != null) {
            switchToDocument(existing);
            return true;
        }
        return false;
    }

    public OpenDocument openDocument(Path path, Score score) {
        Path normalized = path.toAbsolutePath().normalize();
        OpenDocument existing = openDocuments.get(normalized);
        if (existing != null) {
            switchToDocument(existing);
            return existing;
        }

        OpenDocument doc = new OpenDocument(normalized, score);
        openDocuments.put(normalized, doc);
        switchToDocument(doc);
        return doc;
    }

    public void closeDocument(Path path) {
        if (path == null) return;
        openDocuments.remove(path.toAbsolutePath().normalize());
    }

    public void switchToDocument(OpenDocument document) {
        this.activeDocument = document;
        if (document == null) {
            this.score.set(null);
            this.currentFile.set(null);
        } else {
            if (document.getFile() != null) {
                openDocuments.put(document.getFile().toAbsolutePath().normalize(), document);
            }
            this.score.set(document.getScore());
            this.currentFile.set(document.getFile());
        }
        notifyHistoryChanged();
    }

    public Score getScore() { return score.get(); }
    public void setScore(Score score) {
        if (activeDocument == null) {
            Path file = currentFile.get();
            activeDocument = new OpenDocument(file, score);
            if (file != null) {
                openDocuments.put(file.toAbsolutePath().normalize(), activeDocument);
            }
        } else {
            activeDocument.setScore(score);
            activeDocument.getSelectedIds().clear();
            activeDocument.getHistory().clear();
            activeDocument.resetDepth();
            activeDocument.setDirty(true);
        }
        this.score.set(score);
        notifyHistoryChanged();
    }

    public Path getCurrentFile() { return currentFile.get(); }
    public void setCurrentFile(Path path) {
        if (activeDocument != null) {
            if (activeDocument.getFile() != null) {
                openDocuments.remove(activeDocument.getFile().toAbsolutePath().normalize());
            }
            activeDocument.setFile(path);
            if (path != null) {
                openDocuments.put(path.toAbsolutePath().normalize(), activeDocument);
            }
        }
        currentFile.set(path);
    }

    public ScoreMode getActiveMode() {
        return activeDocument != null ? activeDocument.getActiveMode() : null;
    }

    public void setActiveMode(ScoreMode activeMode) {
        if (activeDocument != null) {
            activeDocument.setActiveMode(activeMode);
        }
    }

    public ScoreModeLayout getCurrentLayout() {
        return activeDocument != null ? activeDocument.getCurrentLayout() : null;
    }

    public void setCurrentLayout(ScoreModeLayout currentLayout) {
        if (activeDocument != null) {
            activeDocument.setCurrentLayout(currentLayout);
        }
    }

    public Set<String> getSelectedIds() {
        if (activeDocument == null) return Collections.emptySet();
        return Collections.unmodifiableSet(activeDocument.getSelectedIds());
    }

    public void select(String id) {
        if (activeDocument != null && id != null) {
            activeDocument.getSelectedIds().add(id);
        }
    }

    public void deselect(String id) {
        if (activeDocument != null) {
            activeDocument.getSelectedIds().remove(id);
        }
    }

    public void clearSelection() {
        if (activeDocument != null) {
            activeDocument.getSelectedIds().clear();
        }
    }

    public HistoryManager getHistory() {
        return activeDocument != null ? activeDocument.getHistory() : emptyHistory;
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
        if (activeDocument == null) return;
        activeDocument.getHistory().execute(command);
        activeDocument.recordExecute();
        notifyHistoryChanged();
    }

    public boolean isDirty() {
        return activeDocument != null && activeDocument.isDirty();
    }

    public void setDirty(boolean dirty) {
        if (activeDocument == null) return;
        if (!dirty) {
            activeDocument.markSaved();
            notifyHistoryChanged();
        } else if (!activeDocument.isDirty()) {
            activeDocument.setDirty(true);
            notifyHistoryChanged();
        }
    }

    public boolean canUndo() {
        return activeDocument != null && activeDocument.getHistory().canUndo();
    }

    public boolean canRedo() {
        return activeDocument != null && activeDocument.getHistory().canRedo();
    }

    public void undo() {
        if (activeDocument != null && activeDocument.getHistory().canUndo()) {
            activeDocument.getHistory().undo();
            activeDocument.recordUndo();
            notifyHistoryChanged();
        }
    }

    public void redo() {
        if (activeDocument != null && activeDocument.getHistory().canRedo()) {
            activeDocument.getHistory().redo();
            activeDocument.recordRedo();
            notifyHistoryChanged();
        }
    }
}