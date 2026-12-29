package org.example.musicscorebuilder.mainwindow.left.palette.repeats;

import org.example.musicscorebuilder.EditorContext;

public class RepeatsController {
    private final RepeatsView view;
    private final EditorContext context;

    public RepeatsController(RepeatsView view, EditorContext context) {
        this.view = view;
        this.context = context;
        view.setOnAction(this::handleAction);
    }

    private void handleAction(RepeatAction action) {
        view.setSelected(action);
        System.out.println("Wybrano repetycję: " + action);
    }
}
