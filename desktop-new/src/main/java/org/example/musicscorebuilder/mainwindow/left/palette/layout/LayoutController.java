package org.example.musicscorebuilder.mainwindow.left.palette.layout;

import org.example.musicscorebuilder.EditorContext;

public class LayoutController {
    private final LayoutView view;
    private final EditorContext context;

    public LayoutController(LayoutView view, EditorContext context) {
        this.view = view;
        this.context = context;
        view.setOnAction(this::handleAction);
    }

    private void handleAction(LayoutAction action) {
        view.setSelected(action);
        System.out.println("Wybrano: " + action);
    }
}
