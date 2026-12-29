package org.example.musicscorebuilder.mainwindow.left.palette.barlines;

import javafx.scene.Node;
import java.util.function.Supplier;

public enum BarLineAction {
    SINGLE(BarLineIcons::single),
    DOUBLE_LIGHT(BarLineIcons::doubleLight),
    REPEAT_LEFT(BarLineIcons::repeatLeft),
    REPEAT_RIGHT(BarLineIcons::repeatRight),
    REPEAT_BOTH(BarLineIcons::repeatBoth),

    HEAVY(BarLineIcons::heavy),
    DOUBLE_HEAVY(BarLineIcons::doubleHeavy),
    FINAL_REVERSED(BarLineIcons::finalReversed),
    FINAL(BarLineIcons::finalBar),
    DASHED(BarLineIcons::dashed),

    TICK_SHORT(BarLineIcons::tickShort),
    TICK_LONG(BarLineIcons::tickLong),
    SHORT(BarLineIcons::shortBar),
    SHORTER(BarLineIcons::shorter),
    DOTTED(BarLineIcons::dotted),

    NONE(BarLineIcons::none);

    private final Supplier<Node> iconFactory;

    BarLineAction(Supplier<Node> iconFactory) {
        this.iconFactory = iconFactory;
    }

    public Node createIcon() {
        return iconFactory != null ? iconFactory.get() : null;
    }
}