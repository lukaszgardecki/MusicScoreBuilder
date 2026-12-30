package org.example.musicscorebuilder.mainwindow.right.songinspector.songmode;

import org.example.musicscorebuilder.EditorContext;

public class SongModeController {
    private final SongModeView view;
    private final EditorContext context;

    public SongModeController(SongModeView view, EditorContext context) {
        this.view = view;
        this.context = context;
        view.setOnAction(this::handleAction);
    }

    private void handleAction(SongModeAction action) {
        switch (action) {

        }
    }
}
