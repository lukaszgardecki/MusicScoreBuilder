package org.example.musicscorebuilder.mainwindow.right.songinspector.songmode;

import javafx.scene.control.TitledPane;

import java.util.function.Consumer;

public class SongModeView extends TitledPane {
    private Consumer<SongModeAction> onAction;

    public SongModeView(){
        setText("Tryb piosenki");
        setExpanded(false);
    }

    public void setOnAction(Consumer<SongModeAction> onAction) {
        this.onAction = onAction;
    }
}
