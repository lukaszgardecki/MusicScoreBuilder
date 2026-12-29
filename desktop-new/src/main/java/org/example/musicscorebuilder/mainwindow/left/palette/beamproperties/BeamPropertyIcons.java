package org.example.musicscorebuilder.mainwindow.left.palette.beamproperties;

import javafx.geometry.Bounds;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextBoundsType;
import org.example.musicscorebuilder.FontType;

public final class BeamPropertyIcons {
    private static final double BOX_SIZE = 36.0;
    private static final double LINE_SPACING = 6.0;
    private static final Color INK = Color.web("#111322");

    private static final String NOTE_QUARTER_UP = "\uE1D5";
    private static final String NOTE_EIGHTH_UP  = "\uE1D7";

    private static final double BEAM_H = 2.6;
    private static final double BEAM_GAP = 4.6;

    private static final Font LELAND = loadLeland(LINE_SPACING * 3.6);

    private BeamPropertyIcons() {}

    private static Font loadLeland(double size) {
        Font font = Font.loadFont(FontType.LELAND.getResourcePath(), size);
        return font != null ? font : Font.font("Leland", size);
    }

    public static Node auto() {
        Label label = new Label("AUTO");
        label.setStyle("-fx-font-size: 11px; -fx-font-weight: 700; -fx-text-fill: #111322;");
        return wrap(label);
    }

    public static Node noBeam() {
        Text note = createGlyph(NOTE_EIGHTH_UP);
        return wrap(new Group(note));
    }

    public static Node beamStart() {
        return beamedNote(
                new double[][]{{0.0, 9.0}},
                new double[][]{{0.0, 9.0}}
        );
    }

    public static Node beamMiddle() {
        return beamedNote(
                new double[][]{{-9.0, 18.0}},
                new double[][]{{0.0, 9.0}}
        );
    }

    public static Node beamEnd() {
        return beamedNote(
                new double[][]{{-9.0, 18.0}},
                new double[][]{{-9.0, 18.0}},
                new double[][]{{0.0, 9.0}}
        );
    }

    public static Node beamSub() {
        return beamedNote(
                new double[][]{{-9.0, 18.0}},
                new double[][]{{-9.0, 18.0}}
        );
    }

    private static Node beamedNote(double[][]... beams) {
        Text note = createGlyph(NOTE_QUARTER_UP);
        Bounds b = note.getLayoutBounds();

        double stemX = b.getMaxX() - 0.8;
        double topY = b.getMinY();

        Group g = new Group(note);
        for (int row = 0; row < beams.length; row++) {
            double y = topY + row * BEAM_GAP;
            for (double[] seg : beams[row]) {
                Rectangle r = new Rectangle(stemX + seg[0], y, seg[1], BEAM_H);
                r.setFill(INK);
                g.getChildren().add(r);
            }
        }
        return wrap(g);
    }

    private static Text createGlyph(String smufl) {
        Text t = new Text(smufl);
        t.setFont(LELAND);
        t.setFill(INK);
        t.setBoundsType(TextBoundsType.VISUAL);
        return t;
    }

    private static Node wrap(Node content) {
        StackPane box = new StackPane(content);
        box.setPrefSize(BOX_SIZE, BOX_SIZE);
        box.setMinSize(BOX_SIZE, BOX_SIZE);
        box.setMaxSize(BOX_SIZE, BOX_SIZE);
        box.setAlignment(Pos.CENTER);
        return box;
    }
}