package org.example.musicscorebuilder.mainwindow.left.palette.tempo;

import org.example.musicscorebuilder.mainwindow.left.palette.PaletteSectionView;

public class TempoView extends PaletteSectionView<TempoAction> {
    public TempoView() {
        super("Oznaczenia tempa", 3, TempoAction.values());
    }
}