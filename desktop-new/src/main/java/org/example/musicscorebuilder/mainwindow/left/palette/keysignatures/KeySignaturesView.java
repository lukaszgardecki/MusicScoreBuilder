package org.example.musicscorebuilder.mainwindow.left.palette.keysignatures;

import org.example.musicscorebuilder.mainwindow.left.palette.PaletteSectionView;

public class KeySignaturesView extends PaletteSectionView<KeySignatureAction> {
    public KeySignaturesView() {
        super("Oznaczenia tonacji", 5, KeySignatureAction.values());
    }
}