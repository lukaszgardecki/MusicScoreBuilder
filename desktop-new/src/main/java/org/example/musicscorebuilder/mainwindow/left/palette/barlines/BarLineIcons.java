package org.example.musicscorebuilder.mainwindow.left.palette.barlines;

import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;

import java.util.ArrayList;
import java.util.List;

public final class BarLineIcons {
    private static final Color BAR_COLOR = Color.web("#1a1a2e");
    private static final Color STAFF_COLOR = Color.web("#b5bac4");

    private static final double ICON_W = 46.0;
    private static final double LINE_SPACING = 6.0;
    private static final double H = LINE_SPACING * 4;
    private static final double PIXEL_OFFSET = 0.5;

    private static final double THIN = 1.0;
    private static final double THICK = 3.0;
    private static final double GAP = 2.0;
    private static final double DOT_R = 1.25;

    private BarLineIcons() {}

    public static Node single()        { return onStaff(rect(0, 0, THIN, H)); }
    public static Node heavy()         { return onStaff(rect(0, 0, THICK, H)); }
    public static Node doubleLight()   { return onStaff(rect(0, 0, THIN, H), rect(THIN + GAP, 0, THIN, H)); }
    public static Node doubleHeavy()   { return onStaff(rect(0, 0, THICK, H), rect(THICK + GAP, 0, THICK, H)); }
    public static Node finalBar()      { return onStaff(rect(0, 0, THIN, H), rect(THIN + GAP, 0, THICK, H)); }
    public static Node finalReversed() { return onStaff(rect(0, 0, THICK, H), rect(THICK + GAP, 0, THIN, H)); }

    public static Node repeatLeft() {
        double xThin = THICK + GAP;
        double xDots = xThin + THIN + GAP + DOT_R;
        return onStaff(
                rect(0, 0, THICK, H),
                rect(xThin, 0, THIN, H),
                dot(xDots, LINE_SPACING * 1.5),
                dot(xDots, LINE_SPACING * 2.5)
        );
    }

    public static Node repeatRight() {
        double xThin = DOT_R * 2 + GAP;
        double xThick = xThin + THIN + GAP;
        return onStaff(
                dot(DOT_R, LINE_SPACING * 1.5),
                dot(DOT_R, LINE_SPACING * 2.5),
                rect(xThin, 0, THIN, H),
                rect(xThick, 0, THICK, H)
        );
    }

    public static Node repeatBoth() {
        double xLeftThin = DOT_R * 2 + GAP;
        double xThick = xLeftThin + THIN + GAP;
        double xRightThin = xThick + THICK + GAP;
        double xRightDots = xRightThin + THIN + GAP + DOT_R;
        return onStaff(
                dot(DOT_R, LINE_SPACING * 1.5),
                dot(DOT_R, LINE_SPACING * 2.5),
                rect(xLeftThin, 0, THIN, H),
                rect(xThick, 0, THICK, H),
                rect(xRightThin, 0, THIN, H),
                dot(xRightDots, LINE_SPACING * 1.5),
                dot(xRightDots, LINE_SPACING * 2.5)
        );
    }

    public static Node shorter()   { return onStaff(rect(0, LINE_SPACING * 0.5, THIN, LINE_SPACING * 3)); }
    public static Node shortBar()  { return onStaff(rect(0, LINE_SPACING * 1.0, THIN, LINE_SPACING * 2)); }
    public static Node tickShort() { return onStaff(rect(0, -LINE_SPACING * 0.5, THIN, LINE_SPACING)); }
    public static Node tickLong()  { return onStaff(rect(0, -LINE_SPACING, THIN, LINE_SPACING * 2.0)); }
    public static Node dashed()    { return onStaff(buildDashed(3, 6.0)); }
    public static Node dotted()    { return onStaff(buildDashed(9, 1.0)); }
    public static Node none()      { return onStaff(); }

    private static Node[] buildDashed(int count, double segLen) {
        double gap = (H - (count * segLen)) / (count - 1);
        List<Node> parts = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            double y = i * (segLen + gap);
            parts.add(rect(0, y, THIN, segLen));
        }
        return parts.toArray(new Node[0]);
    }

    private static Node onStaff(Node... barlineNodes) {
        Pane staff = new Pane();
        staff.setSnapToPixel(true);
        staff.setMinSize(ICON_W, H);
        staff.setPrefSize(ICON_W, H);
        staff.setMaxSize(ICON_W, H);

        for (int i = 0; i < 5; i++) {
            double y = Math.round(i * LINE_SPACING) + PIXEL_OFFSET;
            Line line = new Line(0, y, ICON_W, y);
            line.setStroke(STAFF_COLOR);
            line.setStrokeWidth(1.0);
            staff.getChildren().add(line);
        }

        if (barlineNodes.length > 0) {
            Group barline = new Group(barlineNodes);
            barline.setManaged(false);
            double barW = barline.getBoundsInLocal().getWidth();
            barline.setLayoutX(Math.round((ICON_W - barW) / 2.0));
            barline.setLayoutY(0.0);
            staff.getChildren().add(barline);
        }

        return staff;
    }

    private static Rectangle rect(double x, double y, double w, double h) {
        Rectangle r = new Rectangle(Math.round(x), Math.round(y), Math.round(w), Math.round(h));
        r.setFill(BAR_COLOR);
        return r;
    }

    private static Circle dot(double cx, double cy) {
        Circle c = new Circle(cx, cy + PIXEL_OFFSET, DOT_R);
        c.setFill(BAR_COLOR);
        return c;
    }
}