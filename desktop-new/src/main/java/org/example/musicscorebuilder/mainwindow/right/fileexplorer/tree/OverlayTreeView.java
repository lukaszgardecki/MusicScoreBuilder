package org.example.musicscorebuilder.mainwindow.right.fileexplorer.tree;

import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.ScrollBar;
import javafx.scene.control.TreeView;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;

public class OverlayTreeView<T> extends StackPane {
    private static final double SCROLLBAR_RIGHT_MARGIN = 4.0;
    private static final Duration HIDE_DELAY = Duration.millis(800);
    private static final Duration FADE_DURATION = Duration.millis(180);

    private final TreeView<T> treeView;
    private final ScrollBar overlayBar = new ScrollBar();
    private final PauseTransition hideDelay = new PauseTransition(HIDE_DELAY);
    private final FadeTransition fade = new FadeTransition(FADE_DURATION, overlayBar);

    private ScrollBar internalVBar;
    private boolean hovering = false;

    public OverlayTreeView(TreeView<T> treeView) {
        this.treeView = treeView;
        this.treeView.getStyleClass().add("overlay-tree-view");

        initOverlayBar();
        setupVisibilityHandlers();

        getChildren().addAll(treeView, overlayBar);

        treeView.skinProperty().addListener((obs, oldSkin, newSkin) ->
                Platform.runLater(this::bindToInternalScrollBar)
        );
        sceneProperty().addListener((obs, oldScene, newScene) -> {
            if (newScene != null) {
                Platform.runLater(this::bindToInternalScrollBar);
            }
        });
    }

    private void initOverlayBar() {
        overlayBar.setOrientation(Orientation.VERTICAL);
        overlayBar.getStyleClass().add("overlay-scrollbar");
        overlayBar.setOpacity(0);
        overlayBar.setMouseTransparent(true);

        StackPane.setAlignment(overlayBar, Pos.CENTER_RIGHT);
        StackPane.setMargin(overlayBar, new Insets(0, SCROLLBAR_RIGHT_MARGIN, 0, 0));
    }

    private void bindToInternalScrollBar() {
        if (internalVBar != null) {
            return;
        }

        for (Node node : treeView.lookupAll(".scroll-bar")) {
            if (node instanceof ScrollBar sb && sb.getOrientation() == Orientation.VERTICAL) {
                internalVBar = sb;
                break;
            }
        }

        if (internalVBar == null) {
            return;
        }

        overlayBar.minProperty().bind(internalVBar.minProperty());
        overlayBar.maxProperty().bind(internalVBar.maxProperty());
        overlayBar.visibleAmountProperty().bind(internalVBar.visibleAmountProperty());
        overlayBar.valueProperty().bindBidirectional(internalVBar.valueProperty());

        internalVBar.visibleProperty().addListener((obs, oldV, visible) -> updateMouseTransparency());
        internalVBar.valueProperty().addListener((obs, oldV, newV) -> {
            showBar();
            if (!hovering) {
                scheduleHide();
            }
        });

        updateMouseTransparency();
    }

    private void setupVisibilityHandlers() {
        overlayBar.setOnMouseEntered(e -> {
            hovering = true;
            showBar();
        });
        overlayBar.setOnMouseExited(e -> {
            hovering = false;
            scheduleHide();
        });

        hideDelay.setOnFinished(e -> {
            if (!hovering && !overlayBar.isPressed()) {
                fade.stop();
                fade.setToValue(0);
                fade.play();
            }
        });
    }

    private void updateMouseTransparency() {
        boolean scrollable = internalVBar != null && internalVBar.isVisible();
        overlayBar.setMouseTransparent(!scrollable);
        if (!scrollable) {
            overlayBar.setOpacity(0);
        }
    }

    private void showBar() {
        if (internalVBar == null || !internalVBar.isVisible()) {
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
}