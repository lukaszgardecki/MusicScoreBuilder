package org.example.musicscorebuilder.mainwindow.top;

import javafx.scene.layout.VBox;
import org.example.musicscorebuilder.mainwindow.top.menu.MenuBarView;
import org.example.musicscorebuilder.mainwindow.top.toolbar.ToolbarView;

public class TopBarView extends VBox {

    public TopBarView(MenuBarView menu, ToolbarView toolbar) {
        getChildren().addAll(menu, toolbar);
        menu.setViewOrder(-1);
    }
}
