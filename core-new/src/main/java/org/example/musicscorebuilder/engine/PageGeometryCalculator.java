package org.example.musicscorebuilder.engine;

import org.example.musicscorebuilder.music.Page;

final class PageGeometryCalculator {
    private static final double MM_TO_PT = 72.0 / 25.4;
    private static final double DEFAULT_PAGE_GAP_PT = 20.0;

    private PageGeometryCalculator() {}

    static void computePages(Page page, int pageCount, PageLayer target) {
        int needed = pageCount * PageLayer.STRIDE;
        double[] data = target.data;
        if (data == null || data.length < needed) {
            data = new double[Math.max(needed, data == null ? 8 * PageLayer.STRIDE : data.length * 2)];
            target.data = data;
        }

        double w = page.getFormat().getWidthMm() * MM_TO_PT;
        double h = page.getFormat().getHeightMm() * MM_TO_PT;
        double mt = page.getMarginTop() * MM_TO_PT;
        double mb = page.getMarginBottom() * MM_TO_PT;
        double ml = page.getMarginLeft() * MM_TO_PT;
        double mr = page.getMarginRight() * MM_TO_PT;
        double effW = w - ml - mr;
        double effH = h - mt - mb;

        double strideX = w + DEFAULT_PAGE_GAP_PT;
        double x = 0.0;

        for (int i = 0; i < needed; i += PageLayer.STRIDE) {
            data[i + PageLayer.X] = x;
            data[i + PageLayer.Y] = 0.0;
            data[i + PageLayer.W] = w;
            data[i + PageLayer.H] = h;
            data[i + PageLayer.MARGIN_TOP] = mt;
            data[i + PageLayer.MARGIN_BOTTOM] = mb;
            data[i + PageLayer.MARGIN_LEFT] = ml;
            data[i + PageLayer.MARGIN_RIGHT] = mr;
            data[i + PageLayer.EFFECTIVE_W] = effW;
            data[i + PageLayer.EFFECTIVE_H] = effH;
            data[i + PageLayer.OCCUPIED_H] = 0.0;
            x += strideX;
        }

        target.count = pageCount;
    }
}