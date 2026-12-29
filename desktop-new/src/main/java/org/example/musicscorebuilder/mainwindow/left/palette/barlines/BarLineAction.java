package org.example.musicscorebuilder.mainwindow.left.palette.barlines;

import javafx.scene.Node;
import java.util.function.Supplier;

public enum BarLineAction {
    SINGLE(BarLineIcons::single),
    DOUBLE_LIGHT(BarLineIcons::doubleLight),
    DOUBLE_HEAVY(BarLineIcons::doubleHeavy),
    HEAVY(BarLineIcons::heavy),
    FINAL(BarLineIcons::finalBar),
    FINAL_REVERSED(BarLineIcons::finalReversed),
    REPEAT_LEFT(BarLineIcons::repeatLeft),
    REPEAT_RIGHT(BarLineIcons::repeatRight),
    REPEAT_BOTH(BarLineIcons::repeatBoth),
    SHORTER(BarLineIcons::shorter),
    SHORT(BarLineIcons::shortBar),
    TICK_SHORT(BarLineIcons::tickShort),
    TICK_LONG(BarLineIcons::tickLong),
    DOTTED(BarLineIcons::dotted),
    DASHED(BarLineIcons::dashed),
    NONE(BarLineIcons::none);

    private final Supplier<Node> iconFactory;

    BarLineAction(Supplier<Node> iconFactory) {
        this.iconFactory = iconFactory;
    }

    public Node createIcon() {
        return iconFactory != null ? iconFactory.get() : null;
    }
}