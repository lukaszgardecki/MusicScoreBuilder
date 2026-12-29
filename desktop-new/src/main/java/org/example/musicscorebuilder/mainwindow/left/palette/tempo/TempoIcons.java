package org.example.musicscorebuilder.mainwindow.left.palette.tempo;

import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

public final class TempoIcons {
    private static final double BOX_H = 34.0;

    private TempoIcons() {}

    public static Node bold(String value) {
        return text(value, false);
    }

    public static Node boldItalic(String value) {
        return text(value, true);
    }

    private static Node text(String value, boolean italic) {
        Label label = new Label(value);
        label.setStyle(
                "-fx-font-family: 'Times New Roman', 'Georgia', serif;" +
                        "-fx-font-size: 13px;" +
                        "-fx-font-weight: 700;" +
                        (italic ? "-fx-font-style: italic;" : "") +
                        "-fx-text-fill: #111322;"
        );
        return wrap(label);
    }

    private static Node wrap(Node content) {
        StackPane box = new StackPane(content);
        box.setMinHeight(BOX_H);
        box.setPrefHeight(BOX_H);
        box.setAlignment(Pos.CENTER);
        return box;
    }
}