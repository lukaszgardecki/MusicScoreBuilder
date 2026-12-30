package org.example.musicscorebuilder.mainwindow.right.songinspector.songtransposition;

import org.example.musicscorebuilder.EditorContext;

public class SongTranspositionController {
    private final SongTranspositionView view;
    private final EditorContext context;

    public SongTranspositionController(SongTranspositionView view, EditorContext context) {
        this.view = view;
        this.context = context;
        view.setOnAction(this::handleAction);
    }

    private void handleAction(SongTranspositionAction action) {
        switch (action) {

        }
    }
}
