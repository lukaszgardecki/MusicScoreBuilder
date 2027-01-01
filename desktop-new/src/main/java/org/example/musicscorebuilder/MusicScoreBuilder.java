package org.example.musicscorebuilder;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import org.example.musicscorebuilder.mainwindow.MainController;
import org.example.musicscorebuilder.mainwindow.MainWindow;

import java.util.Objects;

public class MusicScoreBuilder extends Application {
    private MainController mainController;
    private MainWindow mainWindow;

    public MusicScoreBuilder() {
        Font.loadFont(getClass().getResourceAsStream(FontType.LELAND.getResourcePath()), 0);
        AppComponents components = AppFactory.createAppComponents();
        this.mainController = components.controller();
        this.mainWindow = components.view();
    }

    @Override
    public void start(Stage stage) {
        Scene scene = new Scene(mainWindow);
        mainController.installShortcuts(scene);
        scene.getStylesheets().addAll(
//                Objects.requireNonNull(getClass().getResource("/styles/center.css")).toExternalForm(),
                Objects.requireNonNull(getClass().getResource("/styles/left.css")).toExternalForm(),
                Objects.requireNonNull(getClass().getResource("/styles/right.css")).toExternalForm(),
                Objects.requireNonNull(getClass().getResource("/styles/forms.css")).toExternalForm(),
                Objects.requireNonNull(getClass().getResource("/styles/toolbar.css")).toExternalForm(),
                Objects.requireNonNull(getClass().getResource("/styles/menubar.css")).toExternalForm()
//                Objects.requireNonNull(getClass().getResource("/styles/sheet.css")).toExternalForm()
        );


        stage.setTitle("MusicScore Builder");
        stage.setWidth(1500);
        stage.setHeight(800);

        stage.setMinWidth(1500);
        stage.setMinHeight(800);

        stage.setMaximized(true);
        stage.setScene(scene);
        stage.show();
    }
}