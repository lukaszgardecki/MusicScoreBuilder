package org.example.musicscorebuilder.mainwindow.center.scorearea;

import javafx.scene.canvas.Canvas;
import javafx.scene.layout.Background;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;

public class ScoreAreaView extends StackPane {
    private final Canvas canvas = new Canvas();

    public ScoreAreaView() {
        setBackground(Background.fill(Color.web("#bcc1cc")));
        setMinSize(0, 0);
        setPrefSize(0, 0);

        canvas.setManaged(false);
        canvas.widthProperty().bind(widthProperty());
        canvas.heightProperty().bind(heightProperty());
        getChildren().add(canvas);
    }

    public Canvas getCanvas() {
        return canvas;
    }
}