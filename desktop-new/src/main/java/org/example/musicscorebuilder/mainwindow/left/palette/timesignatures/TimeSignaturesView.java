package org.example.musicscorebuilder.mainwindow.left.palette.timesignatures;

import org.example.musicscorebuilder.mainwindow.left.palette.PaletteSectionView;

public class TimeSignaturesView extends PaletteSectionView<TimeSignatureAction> {
    public TimeSignaturesView() {
        super("Oznaczenia metryczne", 5, TimeSignatureAction.values());
    }
}