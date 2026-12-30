package org.example.musicscorebuilder.mainwindow.right.songinspector.lyricsphrases;

import javafx.scene.control.TitledPane;

import java.util.function.Consumer;

public class SongLyricsView extends TitledPane {
    private Consumer<SongLyricsAction> onAction;

    public SongLyricsView(){
        setText("Słowa i zwrotki");
        setExpanded(false);
    }

    public void setOnAction(Consumer<SongLyricsAction> onAction) {
        this.onAction = onAction;
    }
}
