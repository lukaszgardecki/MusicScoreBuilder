package org.example.musicscorebuilder.mainwindow.left.palette.layout;

import org.example.musicscorebuilder.mainwindow.left.palette.PaletteSectionView;

public class LayoutView extends PaletteSectionView<LayoutAction> {
    public LayoutView() {
        super("Układ", 4, LayoutAction.values());
    }
}