package org.example.musicscorebuilder.mainwindow.left.palette;

import javafx.geometry.Insets;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import org.example.musicscorebuilder.mainwindow.left.palette.barlines.BarLinesView;

public class PaletteView extends ScrollPane {
    private final BarLinesView barLinesView;
    // kolejne sekcje dopisujesz tak samo:
    // private final BeamPropertiesView beamPropertiesView = new BeamPropertiesView();
    // private final TimeSignaturesView timeSignaturesView = new TimeSignaturesView();
    // private final RepeatsView repeatsView = new RepeatsView();
    // private final KeySignaturesView keySignaturesView = new KeySignaturesView();
    // private final TempoView tempoView = new TempoView();
    // private final LayoutView layoutView = new LayoutView();

    public PaletteView(BarLinesView barLinesView) {
        this.barLinesView = barLinesView;
        setFitToWidth(true);
        setStyle("-fx-background-color: transparent; -fx-background: #ffffff;");

        VBox content = new VBox(10);
        content.setPadding(new Insets(10));
        content.getChildren().addAll(
                barLinesView
                // beamPropertiesView,
                // timeSignaturesView,
                // repeatsView,
                // keySignaturesView,
                // tempoView,
                // layoutView
        );

        setContent(content);
    }
}