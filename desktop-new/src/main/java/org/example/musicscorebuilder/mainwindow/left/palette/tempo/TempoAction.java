package org.example.musicscorebuilder.mainwindow.left.palette.tempo;

import javafx.scene.Node;
import org.example.musicscorebuilder.mainwindow.left.palette.PaletteAction;

import java.util.function.Supplier;

public enum TempoAction implements PaletteAction {
    GRAVE("Grave", () -> TempoIcons.bold("Grave")),
    LARGO("Largo", () -> TempoIcons.bold("Largo")),
    LENTO("Lento", () -> TempoIcons.bold("Lento")),

    LARGHETTO("Larghetto", () -> TempoIcons.bold("Larghetto")),
    ADAGIO("Adagio", () -> TempoIcons.bold("Adagio")),
    ANDANTE("Andante", () -> TempoIcons.bold("Andante")),

    ANDANTINO("Andantino", () -> TempoIcons.bold("Andantino")),
    MODERATO("Moderato", () -> TempoIcons.bold("Moderato")),
    ALLEGRETTO("Allegretto", () -> TempoIcons.bold("Allegretto")),

    ALLEGRO("Allegro", () -> TempoIcons.bold("Allegro")),
    VIVACE("Vivace", () -> TempoIcons.bold("Vivace")),
    PRESTO("Presto", () -> TempoIcons.bold("Presto")),

    PRESTISSIMO("Prestissimo", () -> TempoIcons.bold("Prestissimo")),
    ACCEL("Accelerando", () -> TempoIcons.boldItalic("accel.")),
    ALLARG("Allargando", () -> TempoIcons.boldItalic("allarg.")),

    RALL("Rallentando", () -> TempoIcons.boldItalic("rall.")),
    RIT("Ritardando", () -> TempoIcons.boldItalic("rit.")),
    A_TEMPO("a tempo", () -> TempoIcons.bold("a tempo")),

    TEMPO_PRIMO("tempo primo", () -> TempoIcons.bold("tempo primo")),
    REFRAIN("Refren", () -> TempoIcons.boldItalic("Refren")),
    CUSTOM_TEXT("Tekst własny", () -> TempoIcons.bold("Tekst własny"));

    private final String tooltip;
    private final Supplier<Node> iconFactory;

    TempoAction(String tooltip, Supplier<Node> iconFactory) {
        this.tooltip = tooltip;
        this.iconFactory = iconFactory;
    }

    @Override public Node createIcon() { return iconFactory.get(); }
    @Override public String getTooltip() { return tooltip; }
}