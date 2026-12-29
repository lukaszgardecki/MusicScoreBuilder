package org.example.musicscorebuilder.mainwindow.left.palette.keysignatures;

import javafx.scene.Node;

import java.util.function.Supplier;

public enum KeySignatureAction {
    SHARP_1(() -> KeySignatureIcons.sharps(1)),
    SHARP_2(() -> KeySignatureIcons.sharps(2)),
    SHARP_3(() -> KeySignatureIcons.sharps(3)),
    SHARP_4(() -> KeySignatureIcons.sharps(4)),
    SHARP_5(() -> KeySignatureIcons.sharps(5)),
    SHARP_6(() -> KeySignatureIcons.sharps(6)),
    SHARP_7(() -> KeySignatureIcons.sharps(7)),
    FLAT_7(() -> KeySignatureIcons.flats(7)),
    FLAT_6(() -> KeySignatureIcons.flats(6)),
    FLAT_5(() -> KeySignatureIcons.flats(5)),
    FLAT_4(() -> KeySignatureIcons.flats(4)),
    FLAT_3(() -> KeySignatureIcons.flats(3)),
    FLAT_2(() -> KeySignatureIcons.flats(2)),
    FLAT_1(() -> KeySignatureIcons.flats(1)),
    NONE(KeySignatureIcons::none);

    private final Supplier<Node> iconFactory;

    KeySignatureAction(Supplier<Node> iconFactory) {
        this.iconFactory = iconFactory;
    }

    public Node createIcon() {
        return iconFactory.get();
    }
}