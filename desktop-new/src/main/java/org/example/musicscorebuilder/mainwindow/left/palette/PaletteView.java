package org.example.musicscorebuilder.mainwindow.left.palette;

import javafx.geometry.Insets;
import javafx.scene.layout.VBox;
import org.example.musicscorebuilder.components.OverlayScrollPane;
import org.example.musicscorebuilder.mainwindow.left.palette.barlines.BarLinesView;
import org.example.musicscorebuilder.mainwindow.left.palette.beamproperties.BeamPropertiesView;
import org.example.musicscorebuilder.mainwindow.left.palette.keysignatures.KeySignaturesView;
import org.example.musicscorebuilder.mainwindow.left.palette.layout.LayoutView;
import org.example.musicscorebuilder.mainwindow.left.palette.repeats.RepeatsView;
import org.example.musicscorebuilder.mainwindow.left.palette.tempo.TempoView;
import org.example.musicscorebuilder.mainwindow.left.palette.timesignatures.TimeSignaturesView;

public class PaletteView extends OverlayScrollPane {
    private final BarLinesView barLinesView;
    private final KeySignaturesView keySignaturesView;
    private final TimeSignaturesView timeSignaturesView;
    private final BeamPropertiesView beamPropertiesView;
    private final RepeatsView repeatsView;
    private final TempoView tempoView;
    private final LayoutView layoutView;

    public PaletteView(
            BarLinesView barLinesView, KeySignaturesView keySignaturesView, TimeSignaturesView timeSignaturesView,
            BeamPropertiesView beamPropertiesView, RepeatsView repeatsView, TempoView tempoView, LayoutView layoutView
    ) {
        super(createContent(
                beamPropertiesView,
                keySignaturesView,
                timeSignaturesView,
                repeatsView,
                barLinesView,
                tempoView,
                layoutView
        ));
        this.barLinesView = barLinesView;
        this.keySignaturesView = keySignaturesView;
        this.timeSignaturesView = timeSignaturesView;
        this.beamPropertiesView = beamPropertiesView;
        this.repeatsView = repeatsView;
        this.tempoView = tempoView;
        this.layoutView = layoutView;
    }

    private static VBox createContent(
            BeamPropertiesView beamPropertiesView,
            KeySignaturesView keySignaturesView,
            TimeSignaturesView timeSignaturesView,
            RepeatsView repeatsView,
            BarLinesView barLinesView,
            TempoView tempoView,
            LayoutView layoutView
    ) {
        VBox content = new VBox(10);
        content.setPadding(new Insets(10));
        content.getChildren().addAll(
                beamPropertiesView,
                keySignaturesView,
                timeSignaturesView,
                repeatsView,
                barLinesView,
                tempoView,
                layoutView
        );
        return content;
    }
}