package org.example.musicscorebuilder.mainwindow.top.toolbar;

import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextBoundsType;

public final class ToolbarIcons {

    private ToolbarIcons() {}

    public static Node pencil() {
        double w = 18.0;
        double h = 5.0;

        Path body = new Path(
                new MoveTo(0, 0),
                new LineTo(w, 0),
                new ArcTo(h / 2.0, h / 2.0, 0, w, h, false, true),
                new LineTo(0, h),
                new ClosePath()
        );
        body.setFill(Color.TRANSPARENT);
        body.setStroke(Color.BLACK);
        body.setStrokeWidth(1.4);
        body.setStrokeLineJoin(StrokeLineJoin.ROUND);

        Path tip = new Path(
                new MoveTo(0, 0),
                new LineTo(-5.5, h / 2.0),
                new LineTo(0, h)
        );
        tip.setFill(Color.TRANSPARENT);
        tip.setStroke(Color.BLACK);
        tip.setStrokeWidth(1.4);
        tip.setStrokeLineCap(StrokeLineCap.ROUND);
        tip.setStrokeLineJoin(StrokeLineJoin.ROUND);

        Line eraserLine = new Line(w - 2.0, 0, w - 2.0, h);
        eraserLine.setStroke(Color.BLACK);
        eraserLine.setStrokeWidth(1.4);

        Group pencil = new Group(body, tip, eraserLine);
        pencil.setRotate(-45);
        pencil.setCache(false);
        return pencil;
    }

    public static Node note32() {
        Font font = Font.font("Leland", 24);

        Text base = new Text("\uE1D5");
        base.setFont(font);
        base.setBoundsType(TextBoundsType.VISUAL);

        Text flag = new Text("\uE244");
        flag.setFont(font);
        flag.setBoundsType(TextBoundsType.VISUAL);

        double stemX = base.getLayoutBounds().getMaxX();
        double stemTopY = base.getLayoutBounds().getMinY();

        flag.setLayoutX(stemX - 1.2);
        flag.setLayoutY(stemTopY + 2.5);

        return new Group(base, flag);
    }
    public static Node note16() { return glyph("\uE1D9", 24, 0); }
    public static Node note8() { return glyph("\uE1D7", 24, 0); }
    public static Node note4() { return glyph("\uE1D5", 24, 0); }
    public static Node note2() { return glyph("\uE1D3", 24, 0); }
    public static Node note1() { return glyph("\uE1D2", 24, 8); }
    public static Node dot() { return glyph("\uE1D5 \uE1E7", 24, 0); }
    public static Node rest() { return glyph("\uE4E5", 26, 2); }
    public static Node doubleFlat() { return glyph("\uE264", 32, 1); }
    public static Node flat() { return glyph("\uE260", 32, 1); }
    public static Node natural() { return glyph("\uE261", 32, 1); }
    public static Node sharp() { return glyph("\uE262", 32, 1); }
    public static Node doubleSharp() { return glyph("\uE263", 32, 2); }
    public static Node voice1() { return voice("\uE1D5", "1"); }
    public static Node voice2() { return voice("\uE1D6", "2"); }
    public static Node voice3() { return voice("\uE1D5", "3"); }
    public static Node voice4() { return voice("\uE1D6", "4"); }

    public static Node tie() {
        Font font = Font.font("Leland", 20);

        Text n1 = new Text("\uE1D5");
        n1.setFont(font);
        n1.setBoundsType(TextBoundsType.VISUAL);
        n1.setLayoutX(0);
        n1.setLayoutY(22);

        Text n2 = new Text("\uE1D5");
        n2.setFont(font);
        n2.setBoundsType(TextBoundsType.VISUAL);
        n2.setLayoutX(14);
        n2.setLayoutY(22);

        Path tie = new Path(
                new MoveTo(2, 25.5),
                new QuadCurveTo(10, 32.5, 18, 25.5),
                new QuadCurveTo(10, 30, 2, 25.5)
        );
        tie.setFill(Color.BLACK);
        tie.setStroke(null);

        return new Group(n1, n2, tie);
    }

    public static Node slur() {
        Font font = Font.font("Leland", 20);

        Text n1 = new Text("\uE1D6");
        n1.setFont(font);
        n1.setBoundsType(TextBoundsType.VISUAL);
        n1.setLayoutX(0);
        n1.setLayoutY(15);

        Text n2 = new Text("\uE1D6");
        n2.setFont(font);
        n2.setBoundsType(TextBoundsType.VISUAL);
        n2.setLayoutX(9);
        n2.setLayoutY(13.5);

        Text n3 = new Text("\uE1D6");
        n3.setFont(font);
        n3.setBoundsType(TextBoundsType.VISUAL);
        n3.setLayoutX(18);
        n3.setLayoutY(12);

        Path slur = new Path(
                new MoveTo(2, 11.5),
                new QuadCurveTo(11, 2.5, 22, 8.5),
                new QuadCurveTo(11, 4.5, 2, 11.5)
        );
        slur.setFill(Color.BLACK);
        slur.setStroke(null);

        return new Group(n1, n2, n3, slur);
    }

    private static Node glyph(String smuflGlyph, double fontSize, double translateY) {
        Text icon = new Text(smuflGlyph);
        icon.setFont(Font.font("Leland", fontSize));
        icon.setBoundsType(TextBoundsType.VISUAL);
        icon.setTranslateY(translateY);
        return icon;
    }

    private static Node voice(String noteGlyph, String voiceNumber) {
        Text note = new Text(noteGlyph);
        note.setFont(Font.font("Leland", 20));
        note.setBoundsType(TextBoundsType.VISUAL);

        Text number = new Text(voiceNumber);
        number.getStyleClass().add("voice-number");

        HBox box = new HBox(2, note, number);
        box.setAlignment(Pos.CENTER);
        return box;
    }
}