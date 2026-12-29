package org.example.musicscorebuilder.mainwindow.left.palette.beamproperties;

import org.example.musicscorebuilder.mainwindow.left.palette.PaletteSectionView;

public class BeamPropertiesView extends PaletteSectionView<BeamPropertyAction> {
    public BeamPropertiesView() {
        super("Właściwości belki", 5, BeamPropertyAction.values());
    }
}