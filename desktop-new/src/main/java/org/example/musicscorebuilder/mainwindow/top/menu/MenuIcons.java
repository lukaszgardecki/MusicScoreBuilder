package org.example.musicscorebuilder.mainwindow.top.menu;

import javafx.scene.Node;
import javafx.scene.shape.SVGPath;

public final class MenuIcons {

    private MenuIcons() {}

    public static Node newFile()   { return svg("M6 2h8l4 4v14H6V2zm8 1.5V7h3.5L14 3.5z"); }
    public static Node open()      { return svg("M2 6a2 2 0 0 1 2-2h4l2 2h8a2 2 0 0 1 2 2v10a2 2 0 0 1-2 2H4a2 2 0 0 1-2-2V6z"); }
    public static Node save()      { return svg("M17 3H5a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2V7l-4-4zm-5 16a3 3 0 1 1 0-6 3 3 0 0 1 0 6zm3-10H6V5h9v4z"); }
    public static Node importPdf() { return svg("M19 9h-4V3H9v6H5l7 7 7-7zM5 18v2h14v-2H5z"); }
    public static Node export()    { return svg("M9 16h6v-6h4l-7-7-7 7h4v6zm-4 2v2h14v-2H5z"); }
    public static Node print()     { return svg("M19 8H5c-1.66 0-3 1.34-3 3v6h4v4h12v-4h4v-6c0-1.66-1.34-3-3-3zm-3 11H8v-5h8v5zm3-7c-.55 0-1-.45-1-1s.45-1 1-1 1 .45 1 1-.45 1-1 1zm-1-9H6v4h12V3z"); }

    private static Node svg(String pathData) {
        SVGPath svg = new SVGPath();
        svg.setContent(pathData);
        svg.getStyleClass().add("menu-icon");
        return svg;
    }
}