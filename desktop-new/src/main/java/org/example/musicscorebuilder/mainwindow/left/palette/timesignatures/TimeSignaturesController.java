package org.example.musicscorebuilder.mainwindow.left.palette.timesignatures;

import org.example.musicscorebuilder.EditorContext;

public class TimeSignaturesController {
    private final TimeSignaturesView view;
    private final EditorContext context;

    public TimeSignaturesController(TimeSignaturesView view, EditorContext context) {
        this.view = view;
        this.context = context;
        view.setOnAction(this::handleAction);
    }

    private void handleAction(TimeSignatureAction action) {
        view.setSelected(action);
        System.out.println("Wybrano metrum: " + action);
    }
}