package org.example.musicscorebuilder.mainwindow.left.palette.barlines;

import javafx.scene.Node;
import org.example.musicscorebuilder.mainwindow.left.palette.PaletteAction;

import java.util.function.Supplier;

public enum BarLineAction implements PaletteAction {
    SINGLE("Pojedyncza", BarLineIcons::single),
    DOUBLE_LIGHT("Podwójna", BarLineIcons::doubleLight),
    REPEAT_LEFT("Początek repetycji", BarLineIcons::repeatLeft),
    REPEAT_RIGHT("Koniec repetycji", BarLineIcons::repeatRight),
    REPEAT_BOTH("Koniec i początek repetycji", BarLineIcons::repeatBoth),

    HEAVY("Gruba", BarLineIcons::heavy),
    DOUBLE_HEAVY("Gruba podwójna", BarLineIcons::doubleHeavy),
    FINAL_REVERSED("Odwrócona końcowa", BarLineIcons::finalReversed),
    FINAL("Końcowa", BarLineIcons::finalBar),
    DASHED("Kreskowana", BarLineIcons::dashed),

    TICK_SHORT("Ptaszek 1", BarLineIcons::tickShort),
    TICK_LONG("Ptaszek 2", BarLineIcons::tickLong),
    SHORT("Krótka 1", BarLineIcons::shortBar),
    SHORTER("Krótka 2", BarLineIcons::shorter),
    DOTTED("Kropkowana", BarLineIcons::dotted),

    NONE("Brak", BarLineIcons::none);

    private final String tooltip;
    private final Supplier<Node> iconFactory;

    BarLineAction(String tooltip, Supplier<Node> iconFactory) {
        this.tooltip = tooltip;
        this.iconFactory = iconFactory;
    }

    @Override public Node createIcon() { return iconFactory.get(); }
    @Override public String getTooltip() { return tooltip; }
}