package org.example.musicscorebuilder.components.dialog;

import javafx.scene.layout.Region;
import javafx.scene.shape.SVGPath;

public final class DialogIcons {

    public static final String ADD_SVG =
            "M11 5h2v6h6v2h-6v6h-2v-6H5v-2h6z";

    public static final String ERROR_SVG =
            "M12 2C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm1 15h-2v-2h2v2zm0-4h-2V7h2v6z";

    public static final String DELETE_SVG =
            "M6 19c0 1.1.9 2 2 2h8c1.1 0 2-.9 2-2V7H6v12zM19 4h-3.5l-1-1h-5l-1 1H5v2h14V4z";

    private DialogIcons() {}

    public static Region add() {
        return createIcon(ADD_SVG, "mode-icon", 14);
    }

    public static Region delete() {
        return createIcon(DELETE_SVG, "mode-icon", 14);
    }

    public static Region error() {
        return createIcon(ERROR_SVG, "mode-icon", 14);
    }

    private static Region createIcon(String svgContent, String styleClass, double size) {
        SVGPath path = new SVGPath();
        path.setContent(svgContent);

        Region icon = new Region();
        icon.setShape(path);
        icon.getStyleClass().add(styleClass);
        icon.setMinSize(size, size);
        icon.setPrefSize(size, size);
        icon.setMaxSize(size, size);
        return icon;
    }
}