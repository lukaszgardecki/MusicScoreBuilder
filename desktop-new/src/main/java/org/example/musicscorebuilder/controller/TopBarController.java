package org.example.musicscorebuilder.controller;

import org.example.musicscorebuilder.ui.TopBarView;

public class TopBarController {
    private TopBarView view;
    private MenuBarController menuBarController;
    private ToolbarController toolbarController;

    public TopBarController(TopBarView view, MenuBarController menuBarController, ToolbarController toolbarController) {
        this.view = view;
        this.menuBarController = menuBarController;
        this.toolbarController = toolbarController;
    }
}
