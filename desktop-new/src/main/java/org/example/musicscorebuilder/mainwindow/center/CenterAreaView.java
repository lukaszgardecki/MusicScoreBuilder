package org.example.musicscorebuilder.mainwindow.center;

import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import org.example.musicscorebuilder.mainwindow.center.scorearea.ScoreAreaView;
import org.example.musicscorebuilder.mainwindow.center.tabs.DocumentTabBarView;

public class CenterAreaView extends VBox {
    private final DocumentTabBarView tabBarView = new DocumentTabBarView();
    private final ScoreAreaView scoreAreaView = new ScoreAreaView();

    public CenterAreaView() {
        setMinSize(0, 0);
        setPrefSize(0, 0);

        VBox.setVgrow(scoreAreaView, Priority.ALWAYS);
        getChildren().addAll(tabBarView, scoreAreaView);
    }

    public DocumentTabBarView getTabBarView() {
        return tabBarView;
    }

    public ScoreAreaView getScoreAreaView() {
        return scoreAreaView;
    }
}