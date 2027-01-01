package org.example.musicscorebuilder.music;

import java.util.Objects;

public final class Page {
    private final PageFormat format;
    private final double marginTop;
    private final double marginBottom;
    private final double marginLeft;
    private final double marginRight;

    public Page(
            PageFormat format,
            double marginTop,
            double marginBottom,
            double marginLeft,
            double marginRight
    ) {
        this.format = Objects.requireNonNull(format, "format");
        this.marginTop = marginTop;
        this.marginBottom = marginBottom;
        this.marginLeft = marginLeft;
        this.marginRight = marginRight;
    }

    public static Page defaultA4() {
        return new Page(PageFormat.A4_V, 20.0, 20.0, 18.0, 18.0);
    }

    public PageFormat getFormat() { return format; }
    public double getMarginTop() { return marginTop; }
    public double getMarginBottom() { return marginBottom; }
    public double getMarginLeft() { return marginLeft; }
    public double getMarginRight() { return marginRight; }
}
