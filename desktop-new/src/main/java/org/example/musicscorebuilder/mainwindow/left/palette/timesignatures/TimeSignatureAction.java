package org.example.musicscorebuilder.mainwindow.left.palette.timesignatures;

import javafx.scene.Node;
import org.example.musicscorebuilder.mainwindow.left.palette.PaletteAction;

import java.util.function.Supplier;

public enum TimeSignatureAction implements PaletteAction {
    T_2_4("2/4", () -> TimeSignatureIcons.fraction(2, 4)),
    T_3_4("3/4", () -> TimeSignatureIcons.fraction(3, 4)),
    T_4_4("4/4", () -> TimeSignatureIcons.fraction(4, 4)),
    T_5_4("5/4", () -> TimeSignatureIcons.fraction(5, 4)),
    T_6_4("6/4", () -> TimeSignatureIcons.fraction(6, 4)),

    T_3_8("3/8", () -> TimeSignatureIcons.fraction(3, 8)),
    T_4_8("4/8", () -> TimeSignatureIcons.fraction(4, 8)),
    T_5_8("5/8", () -> TimeSignatureIcons.fraction(5, 8)),
    T_6_8("6/8", () -> TimeSignatureIcons.fraction(6, 8)),
    T_7_8("7/8", () -> TimeSignatureIcons.fraction(7, 8)),

    T_9_8("9/8", () -> TimeSignatureIcons.fraction(9, 8)),
    T_2_2("2/2", () -> TimeSignatureIcons.fraction(2, 2)),
    T_3_2("3/2", () -> TimeSignatureIcons.fraction(3, 2)),
    COMMON("4/4 (C)", TimeSignatureIcons::common),
    CUT("2/2 (alla breve)", TimeSignatureIcons::cut);

    private final String tooltip;
    private final Supplier<Node> iconFactory;

    TimeSignatureAction(String tooltip, Supplier<Node> iconFactory) {
        this.tooltip = tooltip;
        this.iconFactory = iconFactory;
    }

    @Override public Node createIcon() { return iconFactory.get(); }
    @Override public String getTooltip() { return tooltip; }
}