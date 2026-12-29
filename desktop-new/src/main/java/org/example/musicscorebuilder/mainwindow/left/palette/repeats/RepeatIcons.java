package org.example.musicscorebuilder.mainwindow.left.palette.repeats;

import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.LineTo;
import javafx.scene.shape.MoveTo;
import javafx.scene.shape.Path;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextBoundsType;
import org.example.musicscorebuilder.FontType;

public final class RepeatIcons {
    private static final double BOX_H = 34.0;
    private static final double LINE_SPACING = 6.0;
    private static final Color INK = Color.web("#111322");

    // Glify SMuFL (Leland)
    private static final String SEGNO         = "\uE047";
    private static final String CODA          = "\uE048";
    private static final String CODA_SQUARE   = "\uE049";
    private static final String SEGNO_SERPENT = "\uE04A";

    private static final Font LELAND = loadLeland(LINE_SPACING * 4.0);

    private RepeatIcons() {}

    private static Font loadLeland(double size) {
        Font font = Font.loadFont(FontType.LELAND.getResourcePath(), size);
        return font != null ? font : Font.font("Leland", size);
    }

    public static Node segno() {
        return glyph(SEGNO);
    }

    public static Node segnoSerpent() {
        return glyph(SEGNO_SERPENT, 0.72);
    }

    public static Node coda() {
        return glyph(CODA);
    }

    public static Node codaSquare() {
        return glyph(CODA_SQUARE);
    }

    public static Node text(String value) {
        Label label = new Label(value);
        label.setStyle(
                "-fx-font-family: 'Times New Roman', 'Georgia', serif;" +
                        "-fx-font-size: 13px;" +
                        "-fx-font-weight: 500;" +
                        "-fx-text-fill: #111322;"
        );
        return wrap(label);
    }

    public static Node volta(String number, boolean closedRight) {
        double w = 46.0;
        double h = 16.0;

        Path bracket = new Path();
        bracket.setStroke(INK);
        bracket.setStrokeWidth(1.0);
        bracket.setFill(Color.TRANSPARENT);

        bracket.getElements().addAll(
                new MoveTo(0.5, h),
                new LineTo(0.5, 0.5),
                new LineTo(w + 0.5, 0.5)
        );
        if (closedRight) {
            bracket.getElements().add(new LineTo(w + 0.5, h));
        }

        Label numLabel = new Label(number);
        numLabel.setStyle(
                "-fx-font-family: 'Times New Roman', 'Georgia', serif;" +
                        "-fx-font-size: 13px;" +
                        "-fx-font-weight: 700;" +
                        "-fx-text-fill: #111322;"
        );
        numLabel.setLayoutX(3.0);
        numLabel.setLayoutY(1.0);

        Group g = new Group(bracket, numLabel);
        return wrap(g);
    }

    private static Node glyph(String smufl) {
        return glyph(smufl, 1.0);
    }

    private static Node glyph(String smufl, double scale) {
        Text t = new Text(smufl);
        t.setFont(scale == 1.0 ? LELAND : loadLeland(LINE_SPACING * 4.0 * scale));
        t.setFill(INK);
        t.setBoundsType(TextBoundsType.VISUAL);
        return wrap(new Group(t));
    }

    private static Node wrap(Node content) {
        StackPane box = new StackPane(content);
        box.setMinHeight(BOX_H);
        box.setPrefHeight(BOX_H);
        box.setAlignment(Pos.CENTER);
        return box;
    }
}