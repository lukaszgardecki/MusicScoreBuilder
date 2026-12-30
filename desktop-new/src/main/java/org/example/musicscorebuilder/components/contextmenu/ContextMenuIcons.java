package org.example.musicscorebuilder.components.contextmenu;

import javafx.scene.shape.SVGPath;

public final class ContextMenuIcons {

    private static final String COPY_SVG =
            "M16 1H4c-1.1 0-2 .9-2 2v14h2V3h12V1zm3 4H8c-1.1 0-2 .9-2 2v14c0 1.1.9 2 2 2h11c1.1 0 2-.9 2-2V7c0-1.1-.9-2-2-2zm0 16H8V7h11v14z";
    private static final String CUT_SVG =
            "M9.64 7.64c.23-.5.36-1.05.36-1.64 0-2.21-1.79-4-4-4S2 3.79 2 6s1.79 4 4 4c.59 0 1.14-.13 1.64-.36L10 12l-2.36 2.36C7.14 14.13 6.59 14 6 14c-2.21 0-4 1.79-4 4s1.79 4 4 4 4-1.79 4-4c0-.59-.13-1.14-.36-1.64L12 14l7 7h3v-1L9.64 7.64zM6 8c-1.1 0-2-.89-2-2s.9-2 2-2 2 .89 2 2-.9 2-2 2zm0 12c-1.1 0-2-.89-2-2s.9-2 2-2 2 .89 2 2-.9 2-2 2zm6-7.5c-.28 0-.5-.22-.5-.5s.22-.5.5-.5.5.22.5.5-.22.5-.5.5zM19 3l-6 6 2 2 7-7V3h-3z";
    private static final String PASTE_SVG =
            "M19 2h-4.18C14.4.84 13.3 0 12 0c-1.3 0-2.4.84-2.82 2H5c-1.1 0-2 .9-2 2v16c0 1.1.9 2 2 2h14c1.1 0 2-.9 2-2V4c0-1.1-.9-2-2-2zm-7 0c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 1-1zm7 18H5V4h2v3h10V4h2v16z";
    private static final String DUPLICATE_SVG =
            "M16 1H4c-1.1 0-2 .9-2 2v14h2V3h12V1zm3 4H8c-1.1 0-2 .9-2 2v14c0 1.1.9 2 2 2h11c1.1 0 2-.9 2-2V7c0-1.1-.9-2-2-2zm0 16H8V7h11v14zm-5-3h2v-3h3v-2h-3V8h-2v3h-3v2h3v3z";
    private static final String RENAME_SVG =
            "M3 17.25V21h3.75L17.81 9.94l-3.75-3.75L3 17.25zM20.71 7.04c.39-.39.39-1.02 0-1.41l-2.34-2.34c-.39-.39-1.02-.39-1.41 0l-1.83 1.83 3.75 3.75 1.83-1.83z";
    private static final String DELETE_SVG =
            "M6 19c0 1.1.9 2 2 2h8c1.1 0 2-.9 2-2V7H6v12zM19 4h-3.5l-1-1h-5l-1 1H5v2h14V4z";
    private static final String PROPERTIES_SVG =
            "M12 2C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm1 15h-2v-6h2v6zm0-8h-2V7h2v2z";

    private ContextMenuIcons() {}

    public static SVGPath copy() {
        return createSvg(COPY_SVG, "menu-icon-copy");
    }

    public static SVGPath cut() {
        return createSvg(CUT_SVG, "menu-icon-cut");
    }

    public static SVGPath paste() {
        return createSvg(PASTE_SVG, "menu-icon-paste");
    }

    public static SVGPath duplicate() {
        return createSvg(DUPLICATE_SVG, "menu-icon-duplicate");
    }

    public static SVGPath rename() {
        return createSvg(RENAME_SVG, "menu-icon-rename");
    }

    public static SVGPath delete() {
        return createSvg(DELETE_SVG, "menu-icon-delete");
    }

    public static SVGPath properties() {
        return createSvg(PROPERTIES_SVG, "menu-icon-properties");
    }

    private static SVGPath createSvg(String content, String styleClass) {
        SVGPath path = new SVGPath();
        path.setContent(content);
        path.getStyleClass().addAll("menu-icon", styleClass);
        return path;
    }
}