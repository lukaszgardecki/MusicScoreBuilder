package org.example.musicscorebuilder.mainwindow.left.palette.layout;

import javafx.scene.Node;
import org.example.musicscorebuilder.mainwindow.left.palette.PaletteAction;

import java.util.function.Supplier;

public enum LayoutAction implements PaletteAction {
    SYSTEM_BREAK("Łamanie systemu", LayoutIcons::systemBreak),
    VERTICAL_FRAME("Wstaw ramkę pionową", LayoutIcons::verticalFrame),
    TEXT_FRAME("Wstaw ramkę na zwrotki tekstu", LayoutIcons::textFrame);

    private final String tooltip;
    private final Supplier<Node> iconFactory;

    LayoutAction(String tooltip, Supplier<Node> iconFactory) {
        this.tooltip = tooltip;
        this.iconFactory = iconFactory;
    }

    @Override public Node createIcon() { return iconFactory.get(); }
    @Override public String getTooltip() { return tooltip; }
}