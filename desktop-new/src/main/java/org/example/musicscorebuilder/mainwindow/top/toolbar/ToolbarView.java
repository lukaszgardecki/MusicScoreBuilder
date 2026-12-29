package org.example.musicscorebuilder.mainwindow.top.toolbar;

import javafx.geometry.Orientation;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Separator;
import javafx.scene.control.ToolBar;

import java.util.function.Consumer;

import static org.example.musicscorebuilder.mainwindow.top.toolbar.ToolbarAction.*;

public class ToolbarView extends ToolBar {
    private Consumer<ToolbarAction> onAction;

    public ToolbarView() {
        getStyleClass().add("main-toolbar");
        setSnapToPixel(true);

        getItems().addAll(
                separator(),
                btn(TOGGLE_MODE),
                separator(),
                btn(DURATION_32), btn(DURATION_16), btn(DURATION_8),
                btn(DURATION_4),  btn(DURATION_2),  btn(DURATION_1),
                separator(),
                btn(TOGGLE_DOT), btn(CREATE_REST),
                separator(),
                btn(DOUBLE_FLAT), btn(FLAT), btn(NATURAL),
                btn(SHARP),       btn(DOUBLE_SHARP),
                separator(),
                btn(ADD_TIE), btn(ADD_SLUR),
                separator(),
                btn(VOICE_1), btn(VOICE_2),
                btn(VOICE_3), btn(VOICE_4),
                separator(),
                textBtn(ADD_MEASURE, "+"), textBtn(REMOVE_MEASURE, "-")
        );
    }

    public void setOnAction(Consumer<ToolbarAction> onAction) {
        this.onAction = onAction;
    }

    private Separator separator() {
        Separator sep = new Separator(Orientation.VERTICAL);
        sep.setSnapToPixel(true);
        return sep;
    }

    private Button btn(ToolbarAction action) {
        Button button = baseBtn(action);
        button.setGraphic(action.createIcon());
        button.setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
        return button;
    }

    private Button textBtn(ToolbarAction action, String text) {
        Button button = baseBtn(action);
        button.setText(text);
        return button;
    }

    private Button baseBtn(ToolbarAction action) {
        Button button = new Button();
        button.setSnapToPixel(true);
        button.getStyleClass().add("toolbar-btn");
        button.setOnAction(e -> {
            if (onAction != null) {
                onAction.accept(action);
            }
        });
        return button;
    }
}