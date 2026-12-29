package org.example.musicscorebuilder.mainwindow.left.palette;

import org.example.musicscorebuilder.EditorContext;
import org.example.musicscorebuilder.mainwindow.left.palette.barlines.BarLinesController;

public class PaletteController {
    private final PaletteView view;
    private final EditorContext context;
    private final BarLinesController barLinesController;

    public PaletteController(PaletteView view, EditorContext context,  BarLinesController barLinesController) {
        this.view = view;
        this.context = context;
        this.barLinesController = barLinesController;
    }
}
