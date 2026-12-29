package org.example.musicscorebuilder.mainwindow.left.palette;

import javafx.geometry.HPos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.TitledPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;

import java.util.function.Consumer;

public abstract class PaletteSectionView<T extends PaletteAction> extends TitledPane {
    private final GridPane grid = new GridPane();
    private Consumer<T> onAction;

    protected PaletteSectionView(String title, int columns, T[] actions) {
        setText(title);
        setExpanded(true);
        getStyleClass().add("titled-pane");

        grid.getStyleClass().add("palette-grid");
        grid.setSnapToPixel(false);

        double percentWidth = 100.0 / columns;
        for (int i = 0; i < columns; i++) {
            ColumnConstraints col = new ColumnConstraints();
            col.setPercentWidth(percentWidth);
            col.setHgrow(Priority.ALWAYS);
            col.setHalignment(HPos.CENTER);
            grid.getColumnConstraints().add(col);
        }

        for (int i = 0; i < actions.length; i++) {
            grid.add(createButton(actions[i]), i % columns, i / columns);
        }

        setContent(grid);
    }

    public void setOnAction(Consumer<T> onAction) {
        this.onAction = onAction;
    }

    public void setSelected(T action) {
        for (Node node : grid.getChildren()) {
            if (node instanceof Button b) {
                b.getStyleClass().remove("selected");
                if (action != null && action.equals(b.getUserData())) {
                    b.getStyleClass().add("selected");
                }
            }
        }
    }

    private Button createButton(T action) {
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