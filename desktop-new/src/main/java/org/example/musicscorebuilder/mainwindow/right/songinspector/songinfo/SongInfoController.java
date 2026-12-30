package org.example.musicscorebuilder.mainwindow.right.songinspector.songinfo;

import org.example.musicscorebuilder.EditorContext;

public class SongInfoController {
    private final SongInfoView view;
    private final EditorContext context;

    public SongInfoController(SongInfoView view, EditorContext context) {
        this.view = view;
        this.context = context;
        view.setOnAction(this::handleAction);
    }

    private void handleAction(SongInfoAction action) {
        switch (action) {

        }
    }
}
