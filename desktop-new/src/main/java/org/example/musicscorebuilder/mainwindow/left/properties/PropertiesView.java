package org.example.musicscorebuilder.mainwindow.left.properties;

import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TitledPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class PropertiesView extends ScrollPane {
    private final GridPane generalProperties = createGrid();
    private final GridPane frameProperties = createGrid();
    private final GridPane voltaProperties = createGrid();
    private final GridPane tempoProperties = createGrid();

    private final TitledPane generalPane = createSection("Ogólne", generalProperties, true);
    private final TitledPane framePane = createSection("Właściwości ramki", frameProperties, false);
    private final TitledPane voltaPane = createSection("Volta", voltaProperties, false);
    private final TitledPane tempoPane = createSection("Tempo", tempoProperties, false);

    public PropertiesView() {
        setFitToWidth(true);
        setStyle("-fx-background-color: transparent; -fx-background: #ffffff;");

        VBox content = new VBox(10);
        content.setPadding(new Insets(10));
        content.getChildren().addAll(
                generalPane,
                framePane,
                voltaPane,
                tempoPane
        );

        setContent(content);
    }

    private GridPane createGrid() {
        GridPane grid = new GridPane();
        grid.getStyleClass().add("properties-grid");
        grid.setSnapToPixel(false);

        ColumnConstraints leftCol = new ColumnConstraints();
        leftCol.setHgrow(Priority.ALWAYS);
        leftCol.setHalignment(HPos.LEFT);

        ColumnConstraints rightCol = new ColumnConstraints();
        rightCol.setHgrow(Priority.NEVER);
        rightCol.setHalignment(HPos.RIGHT);

        grid.getColumnConstraints().addAll(leftCol, rightCol);
        return grid;
    }

    private TitledPane createSection(String title, GridPane grid, boolean initiallyVisible) {
        TitledPane pane = new TitledPane(title, grid);
        pane.setExpanded(true);
        pane.getStyleClass().add("titled-pane");
        pane.setVisible(initiallyVisible);
        pane.setManaged(initiallyVisible);
        return pane;
    }

    public TitledPane getGeneralPane() { return generalPane; }
    public TitledPane getFramePane() { return framePane; }
    public TitledPane getVoltaPane() { return voltaPane; }
    public TitledPane getTempoPane() { return tempoPane; }

    public GridPane getGeneralProperties() { return generalProperties; }
    public GridPane getFrameProperties() { return frameProperties; }
    public GridPane getVoltaProperties() { return voltaProperties; }
    public GridPane getTempoProperties() { return tempoProperties; }
}
