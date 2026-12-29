package org.example.musicscorebuilder.mainwindow.left.palette;

import org.example.musicscorebuilder.EditorContext;
import org.example.musicscorebuilder.mainwindow.left.palette.barlines.BarLinesController;
import org.example.musicscorebuilder.mainwindow.left.palette.keysignatures.KeySignaturesController;

public class PaletteController {
    private final PaletteView view;
    private final EditorContext context;
    private final BarLinesController barLinesController;
    private final KeySignaturesController keySignaturesController;

    public PaletteController(PaletteView view, EditorContext context,
                             BarLinesController barLinesController,
                             KeySignaturesController keySignaturesController
    ) {
        this.view = view;
        this.context = context;
        this.barLinesController = barLinesController;
        this.keySignaturesController = keySignaturesController;
    }
}
