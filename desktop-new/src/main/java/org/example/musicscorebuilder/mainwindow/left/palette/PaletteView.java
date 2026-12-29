package org.example.musicscorebuilder.mainwindow.left.palette;

import javafx.geometry.Insets;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import org.example.musicscorebuilder.mainwindow.left.palette.barlines.BarLinesView;
import org.example.musicscorebuilder.mainwindow.left.palette.keysignatures.KeySignaturesView;

public class PaletteView extends ScrollPane {
    private final BarLinesView barLinesView;
    private final KeySignaturesView keySignaturesView;

    public PaletteView(BarLinesView barLinesView,  KeySignaturesView keySignaturesView) {
        this.barLinesView = barLinesView;
        this.keySignaturesView = keySignaturesView;

        setFitToWidth(true);
        setStyle("-fx-background-color: transparent; -fx-background: #ffffff;");

        VBox content = new VBox(10);
        content.setPadding(new Insets(10));
        content.getChildren().addAll(
                barLinesView,
                keySignaturesView
        );

        setContent(content);
    }
}