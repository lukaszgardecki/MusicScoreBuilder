package org.example.musicscorebuilder.mainwindow.left.palette.tempo;

import org.example.musicscorebuilder.EditorContext;

public class TempoController {
    private final TempoView view;
    private final EditorContext context;

    public TempoController(TempoView view, EditorContext context) {
        this.view = view;
        this.context = context;
        view.setOnAction(this::handleAction);
    }

    private void handleAction(TempoAction action) {
        view.setSelected(action);
        System.out.println("Wybrano tempo: " + action);
    }
}
