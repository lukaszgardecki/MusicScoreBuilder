package org.example.musicscorebuilder.mainwindow.left.palette;

import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.ScrollBar;
import javafx.scene.control.ScrollPane;
import javafx.scene.input.ScrollEvent;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;

public class OverlayScrollPane extends StackPane {
    private static final double SCROLLBAR_RIGHT_MARGIN = 4.0;
    private static final Duration HIDE_DELAY = Duration.millis(800);
    private static final Duration FADE_DURATION = Duration.millis(180);

    private final ScrollPane scrollPane = new ScrollPane();
    private final ScrollBar overlayBar = new ScrollBar();
    private final PauseTransition hideDelay = new PauseTransition(HIDE_DELAY);
    private final FadeTransition fade = new FadeTransition(FADE_DURATION, overlayBar);

    private boolean hovering = false;

    public OverlayScrollPane(Node content) {
        initScrollPane(content);
        initOverlayBar();
        bindScrollBar();
        setupScrolling();
        setupVisibilityHandlers(content);

        getChildren().addAll(scrollPane, overlayBar);
    }

    private void initScrollPane(Node content) {
        scrollPane.setContent(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.getStyleClass().add("overlay-scroll-pane");
    }

    private void initOverlayBar() {
        overlayBar.setOrientation(Orientation.VERTICAL);
        overlayBar.getStyleClass().add("overlay-scrollbar");
        overlayBar.setOpacity(0);

        StackPane.setAlignment(overlayBar, Pos.CENTER_RIGHT);
        StackPane.setMargin(overlayBar, new Insets(0, SCROLLBAR_RIGHT_MARGIN, 0, 0));
    }

    private void bindScrollBar() {
        overlayBar.valueProperty().bindBidirectional(scrollPane.vvalueProperty());
        overlayBar.minProperty().bind(scrollPane.vminProperty());
        overlayBar.maxProperty().bind(scrollPane.vmaxProperty());
        overlayBar.visibleProperty().bind(
                scrollPane.needsLayoutProperty().not()
                        .and(scrollPane.viewportBoundsProperty().isNotNull())
        );
    }

    private void setupScrolling() {
        scrollPane.addEventFilter(ScrollEvent.SCROLL, event -> {
            double deltaY = event.getDeltaY();
            double scrollableH = getScrollableHeight();

            if (deltaY == 0 || scrollableH <= 0) {
                return;
            }

            double newV = scrollPane.getVvalue() - (deltaY / scrollableH);
            scrollPane.setVvalue(Math.max(0.0, Math.min(1.0, newV)));
            event.consume();
        });
    }

    private void setupVisibilityHandlers(Node content) {
        scrollPane.viewportBoundsProperty().addListener((obs, oldB, newB) -> updateThumb());
        if (content != null) {
            content.layoutBoundsProperty().addListener((obs, oldB, newB) -> updateThumb());
        }

        overlayBar.setOnMouseEntered(e -> {
            hovering = true;
            showBar();
        });
        overlayBar.setOnMouseExited(e -> {
            hovering = false;
            scheduleHide();
        });

        scrollPane.vvalueProperty().addListener((obs, oldV, newV) -> {
            showBar();
            if (!hovering) {
                scheduleHide();
            }
        });

        hideDelay.setOnFinished(e -> {
            if (!hovering && !overlayBar.isPressed()) {
                fade.stop();
                fade.setToValue(0);
                fade.play();
            }
        });
    }

    private void updateThumb() {
        double viewportH = getViewportHeight();
        double contentH = getContentHeight();

        if (contentH <= viewportH || contentH == 0) {
            overlayBar.setMouseTransparent(true);
            overlayBar.setOpacity(0);
        } else {
            overlayBar.setMouseTransparent(false);
            overlayBar.setVisibleAmount(viewportH / contentH);
        }
    }

    private void showBar() {
        if (getScrollableHeight() <= 0) {
            return;
        }
        hideDelay.stop();
        fade.stop();
        fade.setToValue(1);
        fade.play();
    }

    private void scheduleHide() {
        hideDelay.stop();
        hideDelay.playFromStart();
    }

    private double getViewportHeight() {
        return scrollPane.getViewportBounds() != null
                ? scrollPane.getViewportBounds().getHeight() : 0;
    }

    private double getContentHeight() {
        return scrollPane.getContent() != null
                ? scrollPane.getContent().getLayoutBounds().getHeight() : 0;
    }

    private double getScrollableHeight() {
        return getContentHeight() - getViewportHeight();
    }
}