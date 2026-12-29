package org.example.musicscorebuilder.mainwindow.left.palette;

import org.example.musicscorebuilder.EditorContext;
import org.example.musicscorebuilder.mainwindow.left.palette.barlines.BarLinesController;
import org.example.musicscorebuilder.mainwindow.left.palette.beamproperties.BeamPropertiesController;
import org.example.musicscorebuilder.mainwindow.left.palette.keysignatures.KeySignaturesController;
import org.example.musicscorebuilder.mainwindow.left.palette.repeats.RepeatsController;
import org.example.musicscorebuilder.mainwindow.left.palette.tempo.TempoController;
import org.example.musicscorebuilder.mainwindow.left.palette.timesignatures.TimeSignaturesController;

public class PaletteController {
    private final PaletteView view;
    private final EditorContext context;
    private final BarLinesController barLinesController;
    private final KeySignaturesController keySignaturesController;
    private final TimeSignaturesController timeSignaturesController;
    private final BeamPropertiesController beamPropertiesController;
    private final RepeatsController repeatsController;
    private final TempoController tempoController;

    public PaletteController(PaletteView view, EditorContext context,
                             BarLinesController barLinesController,
                             KeySignaturesController keySignaturesController,
                             TimeSignaturesController timeSignaturesController,
                             BeamPropertiesController beamPropertiesController,
                             RepeatsController repeatsController,
                             TempoController tempoController
    ) {
        this.view = view;
        this.context = context;
        this.barLinesController = barLinesController;
        this.keySignaturesController = keySignaturesController;
        this.timeSignaturesController = timeSignaturesController;
        this.beamPropertiesController = beamPropertiesController;
        this.repeatsController = repeatsController;
        this.tempoController = tempoController;
    }
}
