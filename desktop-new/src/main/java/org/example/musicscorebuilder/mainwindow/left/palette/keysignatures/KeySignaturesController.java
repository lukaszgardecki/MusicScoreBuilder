package org.example.musicscorebuilder.mainwindow.left.palette.keysignatures;

import org.example.musicscorebuilder.EditorContext;

public class KeySignaturesController {
    private final KeySignaturesView view;
    private final EditorContext context;

    public KeySignaturesController(KeySignaturesView view, EditorContext context) {
        this.view = view;
        this.context = context;
        view.setOnAction(this::handleAction);
    }

    private void handleAction(KeySignatureAction action) {
        view.setSelected(action);
        System.out.println("Wybrano tonację: " + action);
    }
}