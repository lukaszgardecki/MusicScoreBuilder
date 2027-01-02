package org.example.musicscorebuilder.mainwindow.center.scorearea;

import javafx.scene.Node;
import javafx.scene.input.MouseButton;

public class Viewport {
    private static final double BOUND_MARGIN = 150.0;

    private static final double MIN_ZOOM = 0.25;
    private static final double MAX_ZOOM = 4.0;
    private static final double ZOOM_STEP = 1.1;

    private double scrollX = 0.0;
    private double scrollY = 0.0;
    private double zoom = 1.0;

    private double contentMinX = 0.0;
    private double contentMinY = 0.0;
    private double contentMaxX = 0.0;
    private double contentMaxY = 0.0;

    private double viewW = 0.0;
    private double viewH = 0.0;

    private boolean isPanning = false;
    private double lastMouseX;
    private double lastMouseY;

    public void attachPanning(Node target, Runnable onChanged) {
        target.setOnMousePressed(e -> {
            if (e.getButton() == MouseButton.PRIMARY || e.getButton() == MouseButton.MIDDLE) {
                isPanning = true;
                lastMouseX = e.getX();
                lastMouseY = e.getY();
            }
        });

        target.setOnMouseDragged(e -> {
            if (!isPanning) return;

            double dx = e.getX() - lastMouseX;
            double dy = e.getY() - lastMouseY;
            lastMouseX = e.getX();
            lastMouseY = e.getY();

            if (dx == 0.0 && dy == 0.0) return;

            double prevX = scrollX;
            double prevY = scrollY;

            scrollX -= dx / zoom;
            scrollY -= dy / zoom;
            clamp();

            if (scrollX != prevX || scrollY != prevY) {
                onChanged.run();
            }
        });

        target.setOnMouseReleased(e -> isPanning = false);
    }

    public void attachScrolling(Node target, Runnable onChanged) {
        target.setOnScroll(e -> {
            double dy = e.getDeltaY();
            if (dy == 0.0) return;

            double prevX = scrollX;
            double prevY = scrollY;
            double prevZoom = zoom;

            if (e.isControlDown()) {
                zoomAt(e.getX(), e.getY(), dy > 0.0 ? ZOOM_STEP : 1.0 / ZOOM_STEP);
            } else {
                scrollY -= dy / zoom;
            }

            clamp();
            if (scrollX != prevX || scrollY != prevY || zoom != prevZoom) {
                onChanged.run();
            }
            e.consume();
        });
    }

    private void zoomAt(double mouseX, double mouseY, double factor) {
        double oldZoom = zoom;
        zoom = Math.max(MIN_ZOOM, Math.min(MAX_ZOOM, zoom * factor));
        if (zoom == oldZoom) return;

        double worldX = scrollX + mouseX / oldZoom;
        double worldY = scrollY + mouseY / oldZoom;

        scrollX = worldX - mouseX / zoom;
        scrollY = worldY - mouseY / zoom;
    }

    public void setContentBounds(double minX, double minY, double maxX, double maxY) {
        this.contentMinX = minX;
        this.contentMinY = minY;
        this.contentMaxX = maxX;
        this.contentMaxY = maxY;
        clamp();
    }

    public boolean setViewportSize(double viewW, double viewH) {
        if (this.viewW == viewW && this.viewH == viewH) return false;
        this.viewW = viewW;
        this.viewH = viewH;
        clamp();
        return true;
    }

    public void fitToHeight(double viewportHeight, double pageX, double pageY, double pageH) {
        if (viewportHeight <= 0.0 || pageH <= 0.0) return;

        zoom = viewportHeight / pageH;
        scrollX = pageX;
        scrollY = pageY;
        clamp();
    }

    public ViewportState captureState() {
        return new ViewportState(scrollX, scrollY, zoom);
    }

    public void restoreState(ViewportState state) {
        if (state == null) return;
        this.zoom = Math.max(MIN_ZOOM, Math.min(MAX_ZOOM, state.zoom()));
        this.scrollX = state.scrollX();
        this.scrollY = state.scrollY();
        clamp();
    }

    private void clamp() {
        if (viewW <= 0.0 || viewH <= 0.0) return;

        double visibleW = viewW / zoom;
        double visibleH = viewH / zoom;
        double margin = BOUND_MARGIN / zoom;

        scrollX = clampAxis(scrollX, contentMinX, contentMaxX, visibleW, margin);
        scrollY = clampAxis(scrollY, contentMinY, contentMaxY, visibleH, margin);
    }

    private static double clampAxis(double scroll, double contentMin, double contentMax, double visible, double margin) {
        double contentSize = contentMax - contentMin;
        if (contentSize + 2.0 * margin <= visible) {
            double min = contentMax - visible;
            double max = contentMin;
            return Math.max(min, Math.min(scroll, max));
        } else {
            double min = contentMin - margin;
            double max = contentMax + margin - visible;
            return Math.max(min, Math.min(scroll, max));
        }
    }

    public double getScrollX() { return scrollX; }
    public double getScrollY() { return scrollY; }
    public double getZoom() { return zoom; }
}