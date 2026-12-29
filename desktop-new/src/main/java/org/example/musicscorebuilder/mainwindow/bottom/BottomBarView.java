package org.example.musicscorebuilder.mainwindow.bottom;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.paint.Color;

public class BottomBarView extends HBox {
    private final Label statusLabel = new Label("Gotowy");
    private final Label cursorLabel = new Label("Kursor: -");

    public BottomBarView() {
        setSpacing(20);
        setPadding(new Insets(5));
        setBackground(Background.fill(Color.web("#e0e0e0")));
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        getChildren().addAll(statusLabel, spacer, cursorLabel);
    }

    public void setCursorPosition(double x, double y) {
        cursorLabel.setText(String.format("Kursor: %.0f, %.0f", x, y));
    }

    public void clearCursorPosition() {
        cursorLabel.setText("Kursor: -");
    }
}