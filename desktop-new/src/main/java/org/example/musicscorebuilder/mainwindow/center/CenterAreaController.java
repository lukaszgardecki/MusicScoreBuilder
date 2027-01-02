package org.example.musicscorebuilder.mainwindow.center;

import org.example.musicscorebuilder.EditorContext;
import org.example.musicscorebuilder.layout.ScoreModeLayout;
import org.example.musicscorebuilder.mainwindow.center.scorearea.ScoreAreaController;
import org.example.musicscorebuilder.mainwindow.center.scorearea.ViewportState;
import org.example.musicscorebuilder.mainwindow.center.tabs.DocumentTabBarController;

import java.util.function.BiConsumer;

public class CenterAreaController {
    private final DocumentTabBarController tabBarController;
    private final ScoreAreaController scoreAreaController;

    public CenterAreaController(CenterAreaView view, EditorContext context) {
        this.tabBarController = new DocumentTabBarController(view.getTabBarView(), context);
        this.scoreAreaController = new ScoreAreaController(view.getScoreAreaView(), context);

        this.tabBarController.setOnCleared(this.scoreAreaController::clear);
        this.tabBarController.setOnBeforeSwitch(previousDoc -> {
            if (previousDoc != null) {
                previousDoc.setViewportState(scoreAreaController.captureViewportState());
            }
        });
    }

    public DocumentTabBarController getTabBarController() {
        return tabBarController;
    }

    public ScoreAreaController getScoreAreaController() {
        return scoreAreaController;
    }

    public void setLayout(ScoreModeLayout layout) {
        scoreAreaController.setLayout(layout);
    }

    public ViewportState captureViewportState() {
        return scoreAreaController.captureViewportState();
    }

    public void restoreViewportState(ViewportState state) {
        scoreAreaController.restoreViewportState(state);
    }

    public void requestRender() {
        scoreAreaController.requestRender();
    }

    public void setOnCursorMoved(BiConsumer<Double, Double> onMove, Runnable onExit) {
        scoreAreaController.setOnCursorMoved(onMove, onExit);
    }
}