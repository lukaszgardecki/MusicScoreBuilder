package org.example.musicscorebuilder.mainwindow.right.songinspector.lyricsphrases;

import org.example.musicscorebuilder.EditorContext;

public class SongLyricsController {
    private final SongLyricsView view;
    private final EditorContext context;

    public SongLyricsController(SongLyricsView view, EditorContext context) {
        this.view = view;
        this.context = context;
        view.setOnAction(this::handleAction);
    }

    private void handleAction(SongLyricsAction action) {
        switch (action) {

        }
    }
}
