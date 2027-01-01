package org.example.musicscorebuilder.mainwindow.top;

import org.example.musicscorebuilder.mainwindow.top.menu.MenuBarController;
import org.example.musicscorebuilder.mainwindow.top.toolbar.ToolbarController;

public class TopBarController {
    private TopBarView view;
    private MenuBarController menuBarController;
    private ToolbarController toolbarController;

    public TopBarController(TopBarView view, MenuBarController menuBarController, ToolbarController toolbarController) {
        this.view = view;
        this.menuBarController = menuBarController;
        this.toolbarController = toolbarController;
    }

    public MenuBarController getMenuBarController() {
        return menuBarController;
    }

    public ToolbarController getToolbarController() {
        return toolbarController;
    }
}
