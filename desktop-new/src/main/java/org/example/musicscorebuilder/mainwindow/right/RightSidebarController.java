package org.example.musicscorebuilder.mainwindow.right;

import org.example.musicscorebuilder.EditorContext;
import org.example.musicscorebuilder.mainwindow.right.fileexplorer.FileExplorerController;

public class RightSidebarController {
    private RightSidebarView view;
    private EditorContext context;
    private FileExplorerController fileExplorerController;

    public RightSidebarController(RightSidebarView view, EditorContext context,  FileExplorerController fileExplorerController) {
        this.view = view;
        this.context = context;
        this.fileExplorerController = fileExplorerController;
    }
}
