package org.example.musicscorebuilder.mainwindow.left.palette.keysignatures;

import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import org.example.musicscorebuilder.FontType;

import java.util.ArrayList;
import java.util.List;

public final class KeySignatureIcons {
    private static final Color SYMBOL_COLOR = Color.web("#1a1a2e");
    private static final Color STAFF_COLOR = Color.web("#b5bac4");

    private static final double ICON_W = 46.0;
    private static final double LINE_SPACING = 5.0;
    private static final double H = LINE_SPACING * 4;
    private static final double PAD_Y = 8.0;
    private static final double PIXEL_OFFSET = 0.5;

    private static final String SHARP = "\uE262";
    private static final String FLAT  = "\uE260";

    private static final Font LELAND = loadLeland(LINE_SPACING * 4.0);

    private static final double[] SHARP_STEPS = {0.0, 1.5, -0.5, 1.0, 2.5, 0.5, 2.0};
    private static final double[] FLAT_STEPS  = {2.0, 0.5, 2.5, 1.0, 3.0, 1.5, 3.5};

    private static final double SHARP_STEP_X = 6.6;
    private static final double FLAT_STEP_X  = 5.8;

    private KeySignatureIcons() {}

    public static Node sharps(int count) {
        return build(SHARP, SHARP_STEPS, SHARP_STEP_X, count);
    }

    public static Node flats(int count) {
        return build(FLAT, FLAT_STEPS, FLAT_STEP_X, count);
    }

    public static Node none() {
        return onStaff();
    }

    private static Node build(String glyph, double[] steps, double stepX, int count) {
        List<Node> nodes = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            Text t = new Text(glyph);
            t.setFont(LELAND);
            t.setFill(SYMBOL_COLOR);
            t.setX(Math.round(i * stepX));
            t.setY(Math.round(steps[i] * LINE_SPACING) + PIXEL_OFFSET);
            nodes.add(t);
        }
        return onStaff(nodes.toArray(new Node[0]));
    }

    private static Font loadLeland(double size) {
        Font font = Font.loadFont(FontType.LELAND.getResourcePath(), size);
        return font != null ? font : Font.font("Leland", size);
    }

    private static Node onStaff(Node... symbolNodes) {
        double totalH = H + PAD_Y * 2;
        Pane staff = new Pane();
        staff.setSnapToPixel(true);
        staff.setMinSize(ICON_W, totalH);
        staff.setPrefSize(ICON_W, totalH);
        staff.setMaxSize(ICON_W, totalH);
        staff.setMouseTransparent(true);
        staff.setClip(new javafx.scene.shape.Rectangle(ICON_W, totalH));

        for (int i = 0; i < 5; i++) {
            double y = Math.round(i * LINE_SPACING + PAD_Y) + PIXEL_OFFSET;
            Line line = new Line(0, y, ICON_W, y);
            line.setStroke(STAFF_COLOR);
            line.setStrokeWidth(1.0);
            staff.getChildren().add(line);
        }

        if (symbolNodes.length > 0) {
            Group group = new Group(symbolNodes);
            group.setManaged(false);
            double groupW = group.getBoundsInLocal().getWidth();
            group.setLayoutX(Math.round((ICON_W - groupW) / 2.0));
            group.setLayoutY(PAD_Y);
            staff.getChildren().add(group);
        }

        return staff;
    }
}