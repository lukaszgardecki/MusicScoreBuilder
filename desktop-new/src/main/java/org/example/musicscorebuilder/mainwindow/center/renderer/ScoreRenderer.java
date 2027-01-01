package org.example.musicscorebuilder.mainwindow.center.renderer;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.shape.StrokeLineJoin;
import org.example.musicscorebuilder.engine.PageLayer;
import org.example.musicscorebuilder.layout.ScoreModeLayout;

public final class ScoreRenderer {
    private static final Color PAGE_FILL = Color.web("#fdfdfd");
    private static final Color PAGE_BORDER = Color.web("#7a7d82");

    private static final double ZOOM_MIN_CURVE = 0.8;
    private static final double ZOOM_RANGE = 3.2;

    private static final double MIN_BORDER_PX = 0.35;
    private static final double BORDER_PX_DELTA = 3.15;

    private static final double MIN_BORDER_ALPHA = 0.18;
    private static final double BORDER_ALPHA_DELTA = 0.82;

    private ScoreRenderer() {}

    public static void renderPages(
            GraphicsContext gc,
            ScoreModeLayout layout,
            double viewX,
            double viewW,
            double zoom
    ) {
        PageLayer pages = layout.pages;
        double[] data = pages.data;
        if (data == null || pages.count == 0) return;

        int limit = pages.count * PageLayer.STRIDE;
        double viewRight = viewX + viewW;

        int firstVisible = -1;
        int lastVisible = -1;
        for (int i = 0; i < limit; i += PageLayer.STRIDE) {
            double x = data[i + PageLayer.X];
            double w = data[i + PageLayer.W];
            if (x + w < viewX) continue;
            if (x > viewRight) break;
            if (firstVisible == -1) firstVisible = i;
            lastVisible = i;
        }
        if (firstVisible == -1) return;

        fillPages(gc, data, firstVisible, lastVisible);
        strokePages(gc, data, firstVisible, lastVisible, zoom);

        fillContentAreas(gc, data, firstVisible, lastVisible, zoom);
    }

    private static void fillPages(GraphicsContext gc, double[] data, int first, int last) {
        gc.setFill(PAGE_FILL);
        for (int i = first; i <= last; i += PageLayer.STRIDE) {
            gc.fillRect(
                    data[i + PageLayer.X],
                    data[i + PageLayer.Y],
                    data[i + PageLayer.W],
                    data[i + PageLayer.H]
            );
        }
    }

    private static void fillContentAreas(GraphicsContext gc, double[] data, int first, int last, double zoom) {
        gc.setFill(Color.RED);
        gc.setLineWidth(1.0 / zoom);

        for (int i = first; i <= last; i += PageLayer.STRIDE) {
            double cx = data[i + PageLayer.X] + data[i + PageLayer.MARGIN_LEFT];
            double cy = data[i + PageLayer.Y] + data[i + PageLayer.MARGIN_TOP];
            double cw = data[i + PageLayer.EFFECTIVE_W];
            double ch = data[i + PageLayer.EFFECTIVE_H];

            gc.fillRect(cx, cy, cw, ch);
        }
    }

    private static void strokePages(GraphicsContext gc, double[] data, int first, int last, double zoom) {
        double t = Math.max(0.0, Math.min(1.0, (zoom - ZOOM_MIN_CURVE) / ZOOM_RANGE));
        double curved = t * t;

        double screenWidth = MIN_BORDER_PX + curved * BORDER_PX_DELTA;
        double alpha = MIN_BORDER_ALPHA + curved * BORDER_ALPHA_DELTA;

        gc.setStroke(PAGE_BORDER);
        gc.setLineWidth(screenWidth / zoom);
        gc.setLineJoin(StrokeLineJoin.ROUND);
        gc.setGlobalAlpha(alpha);

        for (int i = first; i <= last; i += PageLayer.STRIDE) {
            gc.strokeRect(
                    data[i + PageLayer.X],
                    data[i + PageLayer.Y],
                    data[i + PageLayer.W],
                    data[i + PageLayer.H]
            );
        }

        gc.setGlobalAlpha(1.0);
    }
}