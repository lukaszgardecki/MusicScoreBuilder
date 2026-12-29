package org.example.musicscorebuilder.mainwindow.left.palette;

import javafx.scene.Node;

public interface PaletteAction {
    Node createIcon();
    String getTooltip();
}