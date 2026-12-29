package org.example.musicscorebuilder.mainwindow.left;

import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.Background;
import javafx.scene.paint.Color;
import org.example.musicscorebuilder.mainwindow.left.palette.PaletteView;
import org.example.musicscorebuilder.mainwindow.left.properties.PropertiesView;

public class LeftSidebarView extends TabPane {
    private final PaletteView palette;
    private final PropertiesView properties;

    public LeftSidebarView(PaletteView palette, PropertiesView properties) {
        this.palette = palette;
        this.properties = properties;
        setPrefWidth(300);
        setBackground(Background.fill(Color.LIGHTGRAY));
        setTabClosingPolicy(TabClosingPolicy.UNAVAILABLE);

        Tab paletteTab = new Tab("Paleta", palette);
        Tab propertiesTab = new Tab("Właściwości", properties);

        getTabs().addAll(paletteTab, propertiesTab);
    }
}
