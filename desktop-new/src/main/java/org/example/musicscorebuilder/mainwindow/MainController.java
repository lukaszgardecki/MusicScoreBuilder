package org.example.musicscorebuilder.mainwindow;

import org.example.musicscorebuilder.mainwindow.bottom.BottomBarController;
import org.example.musicscorebuilder.mainwindow.center.CenterAreaController;
import org.example.musicscorebuilder.mainwindow.right.RightSidebarController;
import org.example.musicscorebuilder.mainwindow.left.LeftSidebarController;
import org.example.musicscorebuilder.mainwindow.top.TopBarController;

public class MainController {

    public MainController(
            TopBarController top,
            LeftSidebarController left,
            CenterAreaController center,
            RightSidebarController right,
            BottomBarController bottom
    ) {
        center.setOnCursorMoved(
                bottom::updateCursorPosition,
                bottom::clearCursorPosition
        );
    }
}