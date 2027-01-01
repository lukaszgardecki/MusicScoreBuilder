package org.example.musicscorebuilder.mainwindow.right;

import org.example.musicscorebuilder.EditorContext;
import org.example.musicscorebuilder.mainwindow.right.fileexplorer.FileExplorerController;
import org.example.musicscorebuilder.mainwindow.right.songinspector.SongInspectorController;

public class RightSidebarController {
    private final RightSidebarView view;
    private final EditorContext context;
    private final SongInspectorController songInspectorController;
    private final FileExplorerController fileExplorerController;

    public RightSidebarController(RightSidebarView view, EditorContext context,
                                  SongInspectorController songInspectorController,
                                  FileExplorerController fileExplorerController
    ) {
        this.view = view;
        this.context = context;
        this.songInspectorController = songInspectorController;
        this.fileExplorerController = fileExplorerController;
    }

    public FileExplorerController getFileExplorerController() {
        return fileExplorerController;
    }
}