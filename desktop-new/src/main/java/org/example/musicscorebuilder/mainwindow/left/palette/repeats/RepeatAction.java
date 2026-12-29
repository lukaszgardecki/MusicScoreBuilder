package org.example.musicscorebuilder.mainwindow.left.palette.repeats;

import javafx.scene.Node;
import org.example.musicscorebuilder.mainwindow.left.palette.PaletteAction;

import java.util.function.Supplier;

public enum RepeatAction implements PaletteAction {
    SEGNO("Segno", RepeatIcons::segno),
    SEGNO_SERPENT("Segno (serpent)", RepeatIcons::segnoSerpent),
    CODA("Coda", RepeatIcons::coda),
    CODA_SQUARE("Coda (kwadratowa)", RepeatIcons::codaSquare),

    FINE("Fine", () -> RepeatIcons.text("Fine")),
    TO_CODA("Al Coda", () -> RepeatIcons.text("To Coda")),

    DC("Da Capo", () -> RepeatIcons.text("D.C.")),
    DS("Dal Segno", () -> RepeatIcons.text("D.S.")),

    DC_AL_FINE("Da Capo al Fine", () -> RepeatIcons.text("D.C. al Fine")),
    DS_AL_FINE("Dal Segno al Fine", () -> RepeatIcons.text("D.S. al Fine")),

    DC_AL_CODA("Da Capo al Coda", () -> RepeatIcons.text("D.C. al Coda")),
    DS_AL_CODA("Dal Segno al Coda", () -> RepeatIcons.text("D.S. al Coda")),

    VOLTA_1("Prima volta", () -> RepeatIcons.volta("1.", true)),
    VOLTA_2_OPEN("Seconda volta, otwarta", () -> RepeatIcons.volta("2.", false)),
    VOLTA_2("Seconda volta", () -> RepeatIcons.volta("2.", true)),
    VOLTA_3("Terza volta", () -> RepeatIcons.volta("3.", true));

    private final String tooltip;
    private final Supplier<Node> iconFactory;

    RepeatAction(String tooltip, Supplier<Node> iconFactory) {
        this.tooltip = tooltip;
        this.iconFactory = iconFactory;
    }

    @Override public Node createIcon() { return iconFactory.get(); }
    @Override public String getTooltip() { return tooltip; }
}