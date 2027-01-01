package org.example.musicscorebuilder.mainwindow;

import org.example.musicscorebuilder.EditorContext;
import org.example.musicscorebuilder.engine.LayoutEngine;
import org.example.musicscorebuilder.layout.ScoreModeLayout;
import org.example.musicscorebuilder.mainwindow.bottom.BottomBarController;
import org.example.musicscorebuilder.mainwindow.center.CenterAreaController;
import org.example.musicscorebuilder.mainwindow.left.LeftSidebarController;
import org.example.musicscorebuilder.mainwindow.right.RightSidebarController;
import org.example.musicscorebuilder.mainwindow.top.TopBarController;
import org.example.musicscorebuilder.music.ScoreMode;

public class MainController {
    private final EditorContext context;
    private final CenterAreaController center;
    private final LayoutEngine layoutEngine = new LayoutEngine();

    public MainController(
            EditorContext context,
            TopBarController top,
            LeftSidebarController left,
            CenterAreaController center,
            RightSidebarController right,
            BottomBarController bottom
    ) {
        this.context = context;
        this.center = center;

        center.setOnCursorMoved(
                bottom::updateCursorPosition,
                bottom::clearCursorPosition
        );

        if (context.getActiveMode() != null) {
            showScoreMode(context.getActiveMode());
        }
    }

    public void showScoreMode(ScoreMode mode) {
        context.setActiveMode(mode);
        ScoreModeLayout layout = layoutEngine.compute(mode, context.getCurrentLayout());
        center.setLayout(layout);
    }
}