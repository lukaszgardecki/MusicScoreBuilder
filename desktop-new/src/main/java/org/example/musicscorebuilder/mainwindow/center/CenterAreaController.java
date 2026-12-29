package org.example.musicscorebuilder.mainwindow.center;

import java.util.function.BiConsumer;

public class CenterAreaController {
    private final CenterAreaView view;

    public CenterAreaController(CenterAreaView view) {
        this.view = view;
    }

    public void setOnCursorMoved(BiConsumer<Double, Double> onMove, Runnable onExit) {
        view.setOnMouseMoved(e -> onMove.accept(e.getX(), e.getY()));
        view.setOnMouseDragged(e -> onMove.accept(e.getX(), e.getY()));
        view.setOnMouseExited(e -> onExit.run());
    }
}