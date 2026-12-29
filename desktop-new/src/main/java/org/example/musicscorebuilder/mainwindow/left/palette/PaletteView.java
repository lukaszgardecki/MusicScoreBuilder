package org.example.musicscorebuilder.mainwindow.left.palette;

import javafx.geometry.Insets;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import org.example.musicscorebuilder.mainwindow.left.palette.barlines.BarLinesView;
import org.example.musicscorebuilder.mainwindow.left.palette.beamproperties.BeamPropertiesView;
import org.example.musicscorebuilder.mainwindow.left.palette.keysignatures.KeySignaturesView;
import org.example.musicscorebuilder.mainwindow.left.palette.timesignatures.TimeSignaturesView;

public class PaletteView extends ScrollPane {
    private final BarLinesView barLinesView;
    private final KeySignaturesView keySignaturesView;
    private final TimeSignaturesView timeSignaturesView;
    private final BeamPropertiesView beamPropertiesView;

    public PaletteView(
            BarLinesView barLinesView, KeySignaturesView keySignaturesView, TimeSignaturesView timeSignaturesView,
            BeamPropertiesView beamPropertiesView
    ) {
        this.barLinesView = barLinesView;
        this.keySignaturesView = keySignaturesView;
        this.timeSignaturesView = timeSignaturesView;
        this.beamPropertiesView = beamPropertiesView;

        setFitToWidth(true);
        setStyle("-fx-background-color: transparent; -fx-background: #ffffff;");

        VBox content = new VBox(10);
        content.setPadding(new Insets(10));
        content.getChildren().addAll(
                beamPropertiesView,
                keySignaturesView,
                timeSignaturesView,
                barLinesView
        );

        setContent(content);
    }
}