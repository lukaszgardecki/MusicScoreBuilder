package org.example.musicscorebuilder.mainwindow.left.palette.beamproperties;

import javafx.scene.Node;
import org.example.musicscorebuilder.mainwindow.left.palette.PaletteAction;

import java.util.function.Supplier;

public enum BeamPropertyAction implements PaletteAction {
    AUTO("Autobelkowanie", BeamPropertyIcons::auto),
    NO_BEAM("Bez belki", BeamPropertyIcons::noBeam),
    BEAM_START("Złam belkę po lewej", BeamPropertyIcons::beamStart),
    BEAM_JOIN("Złam belki wewnętrzne (ósemki)", BeamPropertyIcons::beamMiddle),
    BEAM_END("Koniec belki", BeamPropertyIcons::beamEnd),
    BEAM_SUB("Połącz belki", BeamPropertyIcons::beamSub);

    private final String tooltip;
    private final Supplier<Node> iconFactory;

    BeamPropertyAction(String tooltip, Supplier<Node> iconFactory) {
        this.tooltip = tooltip;
        this.iconFactory = iconFactory;
    }

    @Override
    public Node createIcon() {
        return iconFactory.get();
    }

    @Override
    public String getTooltip() {
        return tooltip;
    }
}