package org.example.musicscorebuilder.mainwindow.bottom;

import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;

public class BottomBarView extends HBox {

    public BottomBarView() {
        setSpacing(20);
        setPadding(new Insets(5));
        setBackground(Background.fill(Color.web("#e0e0e0")));
        ObservableList<Node> children = getChildren();
        children.add(new Label("Ready"));
        children.add(new Label("Cursor: -"));
    }
}
