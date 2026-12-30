package org.example.musicscorebuilder.mainwindow.right.songinspector;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class SongInspectorView extends VBox {

    public SongInspectorView() {
        setSpacing(8);
        setPadding(new Insets(10));
        getStyleClass().add("right-section");

        Label title = new Label("Inspektor utworu");
        title.getStyleClass().add("section-subtitle-label");

        getChildren().add(title);
    }
}