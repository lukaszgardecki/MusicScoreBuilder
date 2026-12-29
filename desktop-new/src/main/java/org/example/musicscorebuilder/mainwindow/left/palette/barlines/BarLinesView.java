package org.example.musicscorebuilder.mainwindow.left.palette.barlines;

import org.example.musicscorebuilder.mainwindow.left.palette.PaletteSectionView;

public class BarLinesView extends PaletteSectionView<BarLineAction> {
    public BarLinesView() {
        super("Kreski taktowe", 5, BarLineAction.values());
    }
}