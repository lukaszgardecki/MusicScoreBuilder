package org.example.musicscorebuilder.mainwindow.bottom;

public class BottomBarController {
    private final BottomBarView view;

    public BottomBarController(BottomBarView view) {
        this.view = view;
    }

    public void updateCursorPosition(double x, double y) {
        view.setCursorPosition(x, y);
    }

    public void clearCursorPosition() {
        view.clearCursorPosition();
    }
}