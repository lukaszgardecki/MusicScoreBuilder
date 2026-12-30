package org.example.musicscorebuilder.mainwindow.right;

import javafx.geometry.Orientation;
import javafx.scene.control.SplitPane;
import org.example.musicscorebuilder.mainwindow.right.fileexplorer.FileExplorerView;
import org.example.musicscorebuilder.mainwindow.right.songinspector.SongInspectorView;

public class RightSidebarView extends SplitPane {
    private final SongInspectorView songInspectorView;
    private final FileExplorerView fileExplorerView;

    public RightSidebarView(SongInspectorView songInspectorView, FileExplorerView fileExplorerView) {
        this.songInspectorView = songInspectorView;
        this.fileExplorerView = fileExplorerView;

        setOrientation(Orientation.VERTICAL);
        setDividerPositions(0.45);
        getStyleClass().add("right-sidebar");

        getItems().addAll(songInspectorView, fileExplorerView);
    }
}