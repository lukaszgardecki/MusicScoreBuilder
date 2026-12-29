package org.example.musicscorebuilder.mainwindow;

import javafx.scene.layout.BorderPane;
import org.example.musicscorebuilder.mainwindow.bottom.BottomBarView;
import org.example.musicscorebuilder.mainwindow.center.CenterAreaView;
import org.example.musicscorebuilder.mainwindow.left.LeftSidebarView;
import org.example.musicscorebuilder.mainwindow.right.RightSidebarView;
import org.example.musicscorebuilder.mainwindow.top.TopBarView;

public class MainWindow extends BorderPane {

    public MainWindow(
            TopBarView top, LeftSidebarView left, CenterAreaView center, RightSidebarView right, BottomBarView bottom
    ) {
        setTop(top);
        setLeft(left);
        setCenter(center);
        setRight(right);
        setBottom(bottom);
    }
}
