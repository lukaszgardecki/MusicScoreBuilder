package org.example.musicscorebuilder.mainwindow.right.songinspector.songinfo;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TitledPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import java.util.function.BiConsumer;

public class SongInfoView extends TitledPane {
    private final TextField titleField = new TextField();
    private final TextField subtitleField = new TextField();
    private final TextField newNumberField = new TextField();
    private final TextField oldNumberField = new TextField();
    private final TextField composerField = new TextField();

    private GridPane contentForm;
    private BiConsumer<SongInfoAction, String> onAction;
    private boolean updatingFromModel = false;

    public SongInfoView() {
        setText("Informacje o utworze");
        setExpanded(false);
        getStyleClass().add("song-info-pane");

        configureFields();
        contentForm = createForm();
        setContent(contentForm);
        bindListeners();
        setScoreAvailable(false);
    }

    public void setOnAction(BiConsumer<SongInfoAction, String> onAction) {
        this.onAction = onAction;
    }

    public void setScoreAvailable(boolean available) {
        contentForm.setDisable(!available);
        if (!available) {
            setValues("", "", "", "", "");
        }
    }

    public void setValues(String title, String subtitle, String newNumber, String oldNumber, String composer) {
        updatingFromModel = true;
        try {
            setIfChanged(titleField, title);
            setIfChanged(subtitleField, subtitle);
            setIfChanged(newNumberField, newNumber);
            setIfChanged(oldNumberField, oldNumber);
            setIfChanged(composerField, composer);
        } finally {
            updatingFromModel = false;
        }
    }

    private void configureFields() {
        titleField.setPromptText("Tytuł");
        subtitleField.setPromptText("Podtytuł");
        newNumberField.setPromptText("123");
        oldNumberField.setPromptText("123");
        composerField.setPromptText("Kompozytor");
    }

    private GridPane createForm() {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(6);
        grid.setPadding(new Insets(8, 6, 8, 6));

        ColumnConstraints col0 = new ColumnConstraints();
        col0.setHgrow(Priority.ALWAYS);
        col0.setPercentWidth(50);

        ColumnConstraints col1 = new ColumnConstraints();
        col1.setHgrow(Priority.ALWAYS);
        col1.setPercentWidth(50);

        grid.getColumnConstraints().addAll(col0, col1);

        int row = 0;
        addFullWidthField(grid, row++, "Tytuł", titleField);
        addFullWidthField(grid, row++, "Podtytuł", subtitleField);

        VBox newNumBox = labeledField("Nowy numer", newNumberField);
        VBox oldNumBox = labeledField("Stary numer", oldNumberField);
        grid.add(newNumBox, 0, row);
        grid.add(oldNumBox, 1, row);
        row++;

        addFullWidthField(grid, row, "Kompozytor", composerField);
        return grid;
    }

    private void addFullWidthField(GridPane grid, int row, String labelText, TextField field) {
        VBox box = labeledField(labelText, field);
        GridPane.setColumnSpan(box, 2);
        grid.add(box, 0, row);
    }

    private VBox labeledField(String labelText, TextField field) {
        Label label = new Label(labelText);
        label.getStyleClass().add("song-info-label");
        field.getStyleClass().add("song-info-field");
        field.setMaxWidth(Double.MAX_VALUE);

        VBox box = new VBox(4, label, field);
        box.setFillWidth(true);
        return box;
    }

    private void bindListeners() {
        titleField.textProperty().addListener((obs, oldVal, newVal) ->
                emit(SongInfoAction.TITLE_CHANGED, newVal));
        subtitleField.textProperty().addListener((obs, oldVal, newVal) ->
                emit(SongInfoAction.SUBTITLE_CHANGED, newVal));
        newNumberField.textProperty().addListener((obs, oldVal, newVal) ->
                emit(SongInfoAction.NEW_NUMBER_CHANGED, newVal));
        oldNumberField.textProperty().addListener((obs, oldVal, newVal) ->
                emit(SongInfoAction.OLD_NUMBER_CHANGED, newVal));
        composerField.textProperty().addListener((obs, oldVal, newVal) ->
                emit(SongInfoAction.COMPOSER_CHANGED, newVal));
    }

    private void emit(SongInfoAction action, String value) {
        if (!updatingFromModel && onAction != null) {
            onAction.accept(action, value);
        }
    }

    private static void setIfChanged(TextField field, String value) {
        String safe = value != null ? value : "";
        if (!safe.equals(field.getText())) {
            field.setText(safe);
        }
    }
}