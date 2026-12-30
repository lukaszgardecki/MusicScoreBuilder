package org.example.musicscorebuilder.mainwindow.right.songinspector.songinfo;

import javafx.scene.control.TitledPane;

import java.util.function.Consumer;

public class SongInfoView extends TitledPane {
    private Consumer<SongInfoAction> onAction;

    public SongInfoView(){
        setText("Informacje o utworze");
        setExpanded(true);
    }

    public void setOnAction(Consumer<SongInfoAction> onAction) {
        this.onAction = onAction;
    }
}
