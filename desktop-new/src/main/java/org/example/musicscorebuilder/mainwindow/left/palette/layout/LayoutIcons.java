package org.example.musicscorebuilder.mainwindow.left.palette.layout;

import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.LineTo;
import javafx.scene.shape.MoveTo;
import javafx.scene.shape.Path;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;

public final class LayoutIcons {
    private static final double BOX_H = 34.0;
    private static final Color INK = Color.web("#111322");

    private LayoutIcons() {}

    public static Node systemBreak() {
        Rectangle frame = dashedFrame(22, 22, 0.8, 4);

        Path arrowLine = new Path(
                new MoveTo(16.0, 7.5),
                new LineTo(16.0, 13.0),
                new LineTo(9.5, 13.0)
        );
        arrowLine.setStroke(INK);
        arrowLine.setStrokeWidth(2.4);
        arrowLine.setFill(Color.TRANSPARENT);

        Polygon arrowHead = new Polygon(
                5.2, 13.0,
                10.5, 9.2,
                10.5, 16.8
        );
        arrowHead.setFill(INK);

        return wrap(new Group(frame, arrowLine, arrowHead));
    }

    public static Node verticalFrame() {
        Rectangle frame = dashedFrame(18, 18, 0.5, 3);

        Path shaft = new Path(
                new MoveTo(9.0, 6.5),
                new LineTo(9.0, 11.5)
        );
        shaft.setStroke(INK);
        shaft.setStrokeWidth(2.0);

        Polygon topHead = new Polygon(
                9.0, 3.8,
                5.4, 7.6,
                12.6, 7.6
        );
        topHead.setFill(INK);

        Polygon bottomHead = new Polygon(
                9.0, 14.2,
                5.4, 10.4,
                12.6, 10.4
        );
        bottomHead.setFill(INK);

        return wrap(new Group(frame, shaft, topHead, bottomHead));
    }

    public static Node textFrame() {
        Rectangle frame = dashedFrame(26, 24, 0.8, 4);

        Label n1 = miniNumber("1");
        n1.setLayoutX(3.5);
        n1.setLayoutY(1.5);

        Rectangle b1 = new Rectangle(11.0, 4.0, 11.0, 6.5);
        b1.setFill(INK);

        Label n2 = miniNumber("2");
        n2.setLayoutX(3.5);
        n2.setLayoutY(11.5);

        Rectangle b2 = new Rectangle(11.0, 13.5, 11.0, 6.5);
        b2.setFill(INK);

        return wrap(new Group(frame, n1, b1, n2, b2));
    }

    private static Rectangle dashedFrame(double w, double h, double dash, double gap) {
        Rectangle r = new Rectangle(0.5, 0.5, w - 1.0, h - 1.0);
        r.setFill(Color.TRANSPARENT);
        r.setStroke(INK);
        r.setStrokeWidth(1.2);
        r.getStrokeDashArray().addAll(dash, gap);
        return r;
    }

    private static Label miniNumber(String text) {
        Label l = new Label(text);
        l.setStyle(
                "-fx-font-size: 9px;" +
                        "-fx-font-weight: 700;" +
                        "-fx-text-fill: #111322;" +
                        "-fx-padding: 0;"
        );
        return l;
    }

    private static Node wrap(Node content) {
        StackPane box = new StackPane(content);
        box.setMinHeight(BOX_H);
        box.setPrefHeight(BOX_H);
        box.setAlignment(Pos.CENTER);
        return box;
    }
}