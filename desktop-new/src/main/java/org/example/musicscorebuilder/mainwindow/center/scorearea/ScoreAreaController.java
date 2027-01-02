package org.example.musicscorebuilder.mainwindow.center.scorearea;

import javafx.animation.AnimationTimer;
import javafx.application.Platform;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import org.example.musicscorebuilder.EditorContext;
import org.example.musicscorebuilder.OpenDocument;
import org.example.musicscorebuilder.engine.PageLayer;
import org.example.musicscorebuilder.layout.ScoreModeLayout;
import org.example.musicscorebuilder.mainwindow.center.renderer.ScoreRenderer;

import java.util.function.BiConsumer;

public class ScoreAreaController {
    private final ScoreAreaView view;
    private final EditorContext context;
    private final Viewport viewport = new Viewport();

    private final Canvas canvas;
    private final GraphicsContext gc;

    private boolean pendingFit = false;
    private boolean fitScheduled = false;
    private boolean dirty = false;

    private final AnimationTimer renderLoop = new AnimationTimer() {
        @Override
        public void handle(long now) {
            if (!dirty) {
                stop();
                return;
            }
            dirty = false;
            renderNow();
            stop();
        }
    };

    public ScoreAreaController(ScoreAreaView view, EditorContext context) {
        this.view = view;
        this.context = context;
        this.canvas = view.getCanvas();
        this.gc = canvas.getGraphicsContext2D();

        canvas.widthProperty().addListener(obs -> requestRender());
        canvas.heightProperty().addListener(obs -> requestRender());

        viewport.attachPanning(view, this::onViewportChanged);
        viewport.attachScrolling(view, this::onViewportChanged);
    }

    private void onViewportChanged() {
        saveViewportState();
        requestRender();
    }

    private void saveViewportState() {
        OpenDocument active = context.getActiveDocument();
        if (active != null && !pendingFit) {
            active.setViewportState(viewport.captureState());
        }
    }

    public void setLayout(ScoreModeLayout layout) {
        context.setCurrentLayout(layout);
        this.pendingFit = true;
        this.fitScheduled = false;

        updateContentBounds(layout);
        requestRender();
    }

    public ViewportState captureViewportState() {
        return viewport.captureState();
    }

    public void restoreViewportState(ViewportState state) {
        if (state == null) return;
        this.pendingFit = false;
        this.fitScheduled = false;
        viewport.restoreState(state);
        requestRender();
    }

    public void clear() {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
    }

    public void requestRender() {
        if (!dirty) {
            dirty = true;
            renderLoop.start();
        }
    }

    public void setOnCursorMoved(BiConsumer<Double, Double> onMove, Runnable onExit) {
        view.setOnMouseMoved(e -> onMove.accept(e.getX(), e.getY()));
        view.setOnMouseExited(e -> onExit.run());
    }

    private void updateContentBounds(ScoreModeLayout layout) {
        if (layout == null || layout.pages.count == 0) return;

        double[] data = layout.pages.data;
        int limit = layout.pages.count * PageLayer.STRIDE;

        double minX = Double.POSITIVE_INFINITY;
        double minY = Double.POSITIVE_INFINITY;
        double maxX = Double.NEGATIVE_INFINITY;
        double maxY = Double.NEGATIVE_INFINITY;

        for (int i = 0; i < limit; i += PageLayer.STRIDE) {
            double x = data[i + PageLayer.X];
            double y = data[i + PageLayer.Y];
            double w = data[i + PageLayer.W];
            double h = data[i + PageLayer.H];

            if (x < minX) minX = x;
            if (y < minY) minY = y;
            if (x + w > maxX) maxX = x + w;
            if (y + h > maxY) maxY = y + h;
        }

        viewport.setContentBounds(minX, minY, maxX, maxY);
    }

    private void renderNow() {
        ScoreModeLayout layout = context.getCurrentLayout();
        if (layout == null) return;

        double w = canvas.getWidth();
        double h = canvas.getHeight();
        if (w <= 0.0 || h <= 0.0) return;

        viewport.setViewportSize(w, h);

        if (pendingFit && !fitScheduled && layout.pages.count > 0) {
            fitScheduled = true;
            Platform.runLater(() -> {
                ScoreModeLayout current = context.getCurrentLayout();
                double finalW = canvas.getWidth();
                double finalH = canvas.getHeight();
                if (pendingFit && current != null && current.pages.count > 0 && finalW > 0.0 && finalH > 0.0) {
                    double[] data = current.pages.data;
                    viewport.setViewportSize(finalW, finalH);
                    viewport.fitToHeight(
                            finalH,
                            data[PageLayer.X],
                            data[PageLayer.Y],
                            data[PageLayer.H]
                    );
                    pendingFit = false;
                    fitScheduled = false;
                    saveViewportState();
                    requestRender();
                } else {
                    fitScheduled = false;
                }
            });
            return;
        }

        double zoom = viewport.getZoom();
        double scrollX = viewport.getScrollX();
        double scrollY = viewport.getScrollY();

        gc.clearRect(0, 0, w, h);

        gc.save();
        gc.scale(zoom, zoom);
        gc.translate(-scrollX, -scrollY);

        ScoreRenderer.renderPages(gc, layout, scrollX, w / zoom, zoom);

        gc.restore();
    }
}