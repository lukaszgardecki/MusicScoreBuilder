package org.example.musicscorebuilder.mainwindow.top.toolbar;

import javafx.scene.Node;
import java.util.function.Supplier;

public enum ToolbarAction {
    TOGGLE_MODE(ToolbarIcons::pencil),

    DURATION_32(ToolbarIcons::note32),
    DURATION_16(ToolbarIcons::note16),
    DURATION_8(ToolbarIcons::note8),
    DURATION_4(ToolbarIcons::note4),
    DURATION_2(ToolbarIcons::note2),
    DURATION_1(ToolbarIcons::note1),

    TOGGLE_DOT(ToolbarIcons::dot),
    CREATE_REST(ToolbarIcons::rest),

    DOUBLE_FLAT(ToolbarIcons::doubleFlat),
    FLAT(ToolbarIcons::flat),
    NATURAL(ToolbarIcons::natural),
    SHARP(ToolbarIcons::sharp),
    DOUBLE_SHARP(ToolbarIcons::doubleSharp),

    ADD_TIE(ToolbarIcons::tie),
    ADD_SLUR(ToolbarIcons::slur),

    VOICE_1(ToolbarIcons::voice1),
    VOICE_2(ToolbarIcons::voice2),
    VOICE_3(ToolbarIcons::voice3),
    VOICE_4(ToolbarIcons::voice4),

    ADD_MEASURE(null),
    REMOVE_MEASURE(null);

    private final Supplier<Node> iconFactory;

    ToolbarAction(Supplier<Node> iconFactory) {
        this.iconFactory = iconFactory;
    }

    public Node createIcon() {
        return iconFactory != null ? iconFactory.get() : null;
    }
}