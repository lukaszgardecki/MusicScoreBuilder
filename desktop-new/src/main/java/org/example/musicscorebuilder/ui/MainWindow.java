package org.example.musicscorebuilder.ui;

import javafx.scene.layout.BorderPane;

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
