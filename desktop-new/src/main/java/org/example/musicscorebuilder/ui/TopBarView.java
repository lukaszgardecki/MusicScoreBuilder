package org.example.musicscorebuilder.ui;

import javafx.scene.layout.VBox;

public class TopBarView extends VBox {

    public TopBarView(MenuBarView menu, ToolbarView toolbar) {
        getChildren().addAll(menu, toolbar);
        menu.setViewOrder(-1);
    }
}
