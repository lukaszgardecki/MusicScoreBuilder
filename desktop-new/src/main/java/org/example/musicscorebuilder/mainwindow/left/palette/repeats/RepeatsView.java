package org.example.musicscorebuilder.mainwindow.left.palette.repeats;

import org.example.musicscorebuilder.mainwindow.left.palette.PaletteSectionView;

public class RepeatsView extends PaletteSectionView<RepeatAction> {
    public RepeatsView() {
        super("Repetycje", 2, RepeatAction.values());
    }
}