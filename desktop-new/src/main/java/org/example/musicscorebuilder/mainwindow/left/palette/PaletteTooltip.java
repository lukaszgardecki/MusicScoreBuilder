package org.example.musicscorebuilder.mainwindow.left.palette;

import javafx.animation.PauseTransition;
import javafx.geometry.Bounds;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;
import javafx.stage.Popup;
import javafx.util.Duration;

public final class PaletteTooltip {
    private static final Popup POPUP = new Popup();
    private static final Pane ROOT = new Pane();
    private static final Path BUBBLE = new Path();
    private static final Label LABEL = new Label();

    private static final PauseTransition SHOW_DELAY = new PauseTransition(Duration.millis(250));
    private static final PauseTransition HIDE_DELAY = new PauseTransition(Duration.millis(150));

    private static final double ARROW_W = 14.0;
    private static final double ARROW_H = 7.0;
    private static final double RADIUS = 5.0;
    private static final double PAD_X = 10.0;
    private static final double PAD_Y = 6.0;
    private static final double SHADOW_PAD = 10.0;

    private static Node activeOwner;

    static {
        BUBBLE.setFill(Color.web("#f6f7f9"));
        BUBBLE.setStroke(Color.web("#cfd4dc"));
        BUBBLE.setStrokeWidth(1.0);
        BUBBLE.setEffect(new DropShadow(8, 0, 2, Color.rgb(0, 0, 0, 0.16)));

        LABEL.setStyle("-fx-text-fill: #1a1a2e; -fx-font-size: 12px; -fx-font-weight: 700;");
        LABEL.setPadding(new Insets(PAD_Y, PAD_X, PAD_Y, PAD_X));

        ROOT.setStyle("-fx-background-color: transparent;");
        ROOT.setMouseTransparent(true);
        ROOT.getChildren().addAll(BUBBLE, LABEL);

        POPUP.setAutoFix(false);
        POPUP.setConsumeAutoHidingEvents(false);
        POPUP.getContent().add(ROOT);

        HIDE_DELAY.setOnFinished(e -> {
            POPUP.hide();
            activeOwner = null;
        });
    }

    private PaletteTooltip() {}

    public static void install(Node node, String text) {
        if (text == null || text.isBlank()) return;

        node.hoverProperty().addListener((obs, oldVal, isHovering) -> {
            if (isHovering) {
                HIDE_DELAY.stop();
                SHOW_DELAY.stop();
                activeOwner = node;

                if (POPUP.isShowing()) {
                    show(node, text);
                } else {
                    SHOW_DELAY.setOnFinished(e -> show(node, text));
                    SHOW_DELAY.playFromStart();
                }
            } else {
                SHOW_DELAY.stop();
                if (activeOwner == node) {
                    HIDE_DELAY.playFromStart();
                }
            }
        });

        node.setOnMousePressed(e -> hideImmediately());
    }

    private static void hideImmediately() {
        SHOW_DELAY.stop();
        HIDE_DELAY.stop();
        POPUP.hide();
        activeOwner = null;
    }

    private static void show(Node owner, String text) {
        if (owner.getScene() == null || owner.getScene().getWindow() == null) return;

        LABEL.setText(text);
        LABEL.applyCss();
        LABEL.layout();

        double textW = Math.ceil(LABEL.prefWidth(-1));
        double textH = Math.ceil(LABEL.prefHeight(textW));

        double boxX = SHADOW_PAD;
        double boxY = SHADOW_PAD + ARROW_H;
        double boxR = boxX + textW;
        double boxB = boxY + textH;
        double centerX = boxX + textW / 2.0;

        BUBBLE.getElements().setAll(
                new MoveTo(boxX + RADIUS, boxY),
                new LineTo(centerX - ARROW_W / 2.0, boxY),
                new LineTo(centerX, boxY - ARROW_H),
                new LineTo(centerX + ARROW_W / 2.0, boxY),
                new LineTo(boxR - RADIUS, boxY),
                new ArcTo(RADIUS, RADIUS, 0, boxR, boxY + RADIUS, false, true),
                new LineTo(boxR, boxB - RADIUS),
                new ArcTo(RADIUS, RADIUS, 0, boxR - RADIUS, boxB, false, true),
                new LineTo(boxX + RADIUS, boxB),
                new ArcTo(RADIUS, RADIUS, 0, boxX, boxB - RADIUS, false, true),
                new LineTo(boxX, boxY + RADIUS),
                new ArcTo(RADIUS, RADIUS, 0, boxX + RADIUS, boxY, false, true),
                new ClosePath()
        );

        LABEL.setLayoutX(boxX);
        LABEL.setLayoutY(boxY);
        ROOT.setPrefSize(textW + SHADOW_PAD * 2, textH + ARROW_H + SHADOW_PAD * 2);

        Bounds b = owner.localToScreen(owner.getBoundsInLocal());
        double x = Math.round(b.getMinX() + b.getWidth() / 2.0 - centerX);
        double y = Math.round(b.getMaxY() - SHADOW_PAD);

        if (POPUP.isShowing()) {
            POPUP.setX(x);
            POPUP.setY(y);
        } else {
            POPUP.show(owner.getScene().getWindow(), x, y);
        }
    }
}