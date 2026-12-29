package org.example.musicscorebuilder.mainwindow.left.palette.timesignatures;

import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import org.example.musicscorebuilder.FontType;

public final class TimeSignatureIcons {
    private static final Color SYMBOL_COLOR = Color.web("#1a1a2e");
    private static final Color STAFF_COLOR = Color.web("#b5bac4");

    private static final double ICON_W = 46.0;
    private static final double LINE_SPACING = 6.0;
    private static final double H = LINE_SPACING * 4;
    private static final double PAD_Y = 6.0;
    private static final double PIXEL_OFFSET = 0.5;

    private static final Font LELAND = loadLeland(LINE_SPACING * 4.0);

    private static final String COMMON_TIME = "\uE08A";
    private static final String CUT_TIME    = "\uE08B";

    private TimeSignatureIcons() {}

    public static Node fraction(int numerator, int denominator) {
        Text top = createGlyph(toSmuflDigits(numerator));
        Text bottom = createGlyph(toSmuflDigits(denominator));

        double topW = top.getBoundsInLocal().getWidth();
        double bottomW = bottom.getBoundsInLocal().getWidth();
        double maxW = Math.max(topW, bottomW);

        top.setX(Math.round((maxW - topW) / 2.0));
        bottom.setX(Math.round((maxW - bottomW) / 2.0));

        top.setY(Math.round(LINE_SPACING * 1.1));
        bottom.setY(Math.round(LINE_SPACING * 3.15));

        return onStaff(top, bottom);
    }

    public static Node common() {
        Text symbol = createGlyph(COMMON_TIME);
        var b = symbol.getBoundsInLocal();
        symbol.setX(0);
        symbol.setY(Math.round((2.0 * LINE_SPACING) - (b.getMinY() + b.getMaxY()) / 2.0) + 1.0);
        return onStaff(symbol);
    }

    public static Node cut() {
        Text symbol = createGlyph(CUT_TIME);
        var b = symbol.getBoundsInLocal();
        symbol.setX(0);
        symbol.setY(Math.round((2.0 * LINE_SPACING) - (b.getMinY() + b.getMaxY()) / 2.0) + 1.0);
        return onStaff(symbol);
    }

    private static Text createGlyph(String text) {
        Text t = new Text(text);
        t.setFont(LELAND);
        t.setFill(SYMBOL_COLOR);
        return t;
    }

    private static String toSmuflDigits(int number) {
        String s = String.valueOf(number);
        StringBuilder sb = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i++) {
            int digit = s.charAt(i) - '0';
            sb.append((char) ('\uE080' + digit));
        }
        return sb.toString();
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
        staff.setClip(new Rectangle(ICON_W, totalH));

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