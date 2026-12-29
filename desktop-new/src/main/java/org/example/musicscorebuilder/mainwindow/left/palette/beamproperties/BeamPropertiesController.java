package org.example.musicscorebuilder.mainwindow.left.palette.beamproperties;

import org.example.musicscorebuilder.EditorContext;

public class BeamPropertiesController {
    private final BeamPropertiesView view;
    private final EditorContext context;

    public BeamPropertiesController(BeamPropertiesView view, EditorContext context) {
        this.view = view;
        this.context = context;
        view.setOnAction(this::handleAction);
    }

    private void handleAction(BeamPropertyAction action) {
        view.setSelected(action);
        System.out.println("Wybrano metrum: " + action);
    }

}
