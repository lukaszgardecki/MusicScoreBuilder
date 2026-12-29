package org.example.musicscorebuilder.mainwindow.left;

import org.example.musicscorebuilder.mainwindow.left.palette.PaletteController;

public class LeftSidebarController {
    private LeftSidebarView view;
    private PaletteController paletteController;

    public LeftSidebarController(LeftSidebarView view, PaletteController paletteController) {
        this.view = view;
        this.paletteController = paletteController;
    }
}
