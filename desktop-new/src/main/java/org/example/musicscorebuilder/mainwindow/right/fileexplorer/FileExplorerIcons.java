package org.example.musicscorebuilder.mainwindow.right.fileexplorer;

import javafx.scene.shape.SVGPath;

public final class FileExplorerIcons {
    private static final double DEFAULT_SCALE = 0.65;

    private static final String NEW_FOLDER_SVG =
            "M10 4H4c-1.1 0-1.99.9-1.99 2L2 18c0 1.1.9 2 2 2h16c1.1 0 2-.9 2-2V8c0-1.1-.9-2-2-2h-8l-2-2zm5 6v2h2v2h-2v2h-2v-2h-2v-2h2v-2h2z";

    private static final String NEW_FILE_SVG =
            "M14 2H6c-1.1 0-2 .9-2 2v16c0 1.1.9 2 2 2h12c1.1 0 2-.9 2-2V8l-6-6zm2 14h-3v3h-2v-3H8v-2h3v-3h2v3h3v2zm-3-7V3.5L18.5 9H13z";

    private static final String DELETE_SVG =
            "M6 19c0 1.1.9 2 2 2h8c1.1 0 2-.9 2-2V7H6v12zM19 4h-3.5l-1-1h-5l-1 1H5v2h14V4z";

    private static final String FOLDER_SVG =
            "M10 4H4c-1.1 0-2 .9-2 2v12c0 1.1.9 2 2 2h16c1.1 0 2-.9 2-2V8c0-1.1-.9-2-2-2h-8l-2-2z";

    private static final String FILE_SVG =
            "M14 2H6c-1.1 0-2 .9-2 2v16c0 1.1.9 2 2 2h12c1.1 0 2-.9 2-2V8l-6-6zm4 18H6V4h7v5h5v11z";

    private FileExplorerIcons() {}

    public static SVGPath newFolder() {
        return createIcon(NEW_FOLDER_SVG, "explorer-icon");
    }

    public static SVGPath newFile() {
        return createIcon(NEW_FILE_SVG, "explorer-icon");
    }

    public static SVGPath delete() {
        return createIcon(DELETE_SVG, "explorer-icon");
    }

    public static SVGPath folder() {
        return createIcon(FOLDER_SVG, "tree-icon-folder");
    }

    public static SVGPath file() {
        return createIcon(FILE_SVG, "tree-icon-file");
    }

    private static SVGPath createIcon(String content, String styleClass) {
        SVGPath icon = new SVGPath();
        icon.setContent(content);
        icon.setScaleX(DEFAULT_SCALE);
        icon.setScaleY(DEFAULT_SCALE);
        icon.getStyleClass().add(styleClass);
        return icon;
    }
}