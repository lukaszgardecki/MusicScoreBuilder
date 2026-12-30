package org.example.musicscorebuilder.mainwindow.center;

import org.example.musicscorebuilder.EditorContext;

import java.util.function.BiConsumer;

public class CenterAreaController {
    private final CenterAreaView view;
    private final EditorContext context;

    public CenterAreaController(CenterAreaView view,  EditorContext context) {
        this.view = view;
        this.context = context;
    }

    public void setOnCursorMoved(BiConsumer<Double, Double> onMove, Runnable onExit) {
        view.setOnMouseMoved(e -> onMove.accept(e.getX(), e.getY()));
        view.setOnMouseDragged(e -> onMove.accept(e.getX(), e.getY()));
        view.setOnMouseExited(e -> onExit.run());
    }
}