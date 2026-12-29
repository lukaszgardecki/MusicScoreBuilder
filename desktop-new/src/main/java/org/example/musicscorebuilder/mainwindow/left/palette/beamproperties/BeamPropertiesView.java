package org.example.musicscorebuilder.mainwindow.left.palette.beamproperties;

import javafx.geometry.HPos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.TitledPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import org.example.musicscorebuilder.mainwindow.left.palette.PaletteTooltip;

import java.util.function.Consumer;

public class BeamPropertiesView extends TitledPane {
    private static final int COLUMNS = 5;
    private final GridPane grid = new GridPane();
    private Consumer<BeamPropertyAction> onAction;

    public BeamPropertiesView() {
        setText("Właściwości belki");
        setExpanded(true);
        getStyleClass().add("titled-pane");

        grid.getStyleClass().add("palette-grid");
        grid.setSnapToPixel(false);

        double percentWidth = 100.0 / COLUMNS;
        for (int i = 0; i < COLUMNS; i++) {
            ColumnConstraints col = new ColumnConstraints();
            col.setPercentWidth(percentWidth);
            col.setHgrow(Priority.ALWAYS);
            col.setHalignment(HPos.CENTER);
            grid.getColumnConstraints().add(col);
        }

        BeamPropertyAction[] actions = BeamPropertyAction.values();
        for (int i = 0; i < actions.length; i++) {
            grid.add(btn(actions[i]), i % COLUMNS, i / COLUMNS);
        }

        setContent(grid);
    }

    public void setOnAction(Consumer<BeamPropertyAction> onAction) {
        this.onAction = onAction;
    }

    public void setSelected(BeamPropertyAction action) {
        for (Node node : grid.getChildren()) {
            if (node instanceof Button b) {
                b.getStyleClass().remove("selected");
                if (action != null && action.equals(b.getUserData())) {
                    b.getStyleClass().add("selected");
                }
            }
        }
    }

    private Button btn(BeamPropertyAction action) {
        Button button = new Button();
        button.setUserData(action);
        button.setGraphic(action.createIcon());
        button.setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setSnapToPixel(true);
        button.getStyleClass().add("palette-btn");

        PaletteTooltip.install(button, action.getTooltip());

        button.setOnAction(e -> {
            if (onAction != null) {
                onAction.accept(action);
            }
        });
        return button;
    }
}