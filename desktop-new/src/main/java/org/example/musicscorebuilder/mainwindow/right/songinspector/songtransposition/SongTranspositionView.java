package org.example.musicscorebuilder.mainwindow.right.songinspector.songtransposition;

import javafx.scene.control.TitledPane;

import java.util.function.Consumer;

public class SongTranspositionView extends TitledPane {
    private Consumer<SongTranspositionAction> onAction;

    public SongTranspositionView(){
        setText("Transpozycja");
        setExpanded(false);
    }

    public void setOnAction(Consumer<SongTranspositionAction> onAction) {
        this.onAction = onAction;
    }
}
