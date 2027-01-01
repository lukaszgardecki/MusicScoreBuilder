package org.example.musicscorebuilder.history;

public interface UndoableCommand {
    void execute();
    void undo();
}