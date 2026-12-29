package org.example.musicscorebuilder.mainwindow.left.palette.keysignatures;

import javafx.scene.Node;
import org.example.musicscorebuilder.mainwindow.left.palette.PaletteAction;

import java.util.function.Supplier;

public enum KeySignatureAction implements PaletteAction {
    SHARP_1("G-dur/e-moll", () -> KeySignatureIcons.sharps(1)),
    SHARP_2("D-dur/h-moll", () -> KeySignatureIcons.sharps(2)),
    SHARP_3("A-dur/fis-moll", () -> KeySignatureIcons.sharps(3)),
    SHARP_4("E-dur/cis-moll", () -> KeySignatureIcons.sharps(4)),
    SHARP_5("H-dur/gis-moll", () -> KeySignatureIcons.sharps(5)),
    SHARP_6("Fis-dur/dis-moll", () -> KeySignatureIcons.sharps(6)),
    SHARP_7("Cis-dur/ais-moll", () -> KeySignatureIcons.sharps(7)),
    FLAT_7("Ces-dur/as-moll", () -> KeySignatureIcons.flats(7)),
    FLAT_6("Ges-dur/es-moll", () -> KeySignatureIcons.flats(6)),
    FLAT_5("Des-dur/b-moll", () -> KeySignatureIcons.flats(5)),
    FLAT_4("As-dur/f-moll", () -> KeySignatureIcons.flats(4)),
    FLAT_3("Es-dur/c-moll", () -> KeySignatureIcons.flats(3)),
    FLAT_2("B-dur/g-moll", () -> KeySignatureIcons.flats(2)),
    FLAT_1("F-dur/d-moll", () -> KeySignatureIcons.flats(1)),
    NONE("C-dur/a-moll", KeySignatureIcons::none);

    private final String tooltip;
    private final Supplier<Node> iconFactory;

    KeySignatureAction(String tooltip, Supplier<Node> iconFactory) {
        this.tooltip = tooltip;
        this.iconFactory = iconFactory;
    }

    @Override public Node createIcon() { return iconFactory.get(); }
    @Override public String getTooltip() { return tooltip; }
}