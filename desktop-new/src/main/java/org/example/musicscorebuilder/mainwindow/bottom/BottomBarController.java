package org.example.musicscorebuilder.mainwindow.bottom;

import org.example.musicscorebuilder.EditorContext;

public class BottomBarController {
    private final BottomBarView view;
    private final EditorContext context;

    public BottomBarController(BottomBarView view,  EditorContext context) {
        this.view = view;
        this.context = context;
    }

    public void updateCursorPosition(double x, double y) {
        view.setCursorPosition(x, y);
    }

    public void clearCursorPosition() {
        view.clearCursorPosition();
    }
}