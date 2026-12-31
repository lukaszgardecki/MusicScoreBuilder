package org.example.musicscorebuilder.mainwindow.right.songinspector.songtransposition;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TitledPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.util.function.Consumer;

public class SongTranspositionView extends TitledPane {
    private final VBox content = new VBox(10);

    private final Button prevKeyBtn = new Button("◀");
    private final Label defaultKeyLabel = new Label("—");
    private final Button nextKeyBtn = new Button("▶");

    private final CheckBox maxUpCheck = new CheckBox("Max w górę");
    private final Label maxUpValueLabel = new Label("—");
    private final Button maxUpMinusBtn = new Button("−");
    private final Button maxUpPlusBtn = new Button("+");

    private final CheckBox maxDownCheck = new CheckBox("Max w dół");
    private final Label maxDownValueLabel = new Label("—");
    private final Button maxDownMinusBtn = new Button("−");
    private final Button maxDownPlusBtn = new Button("+");

    private Consumer<SongTranspositionAction> onAction;
    private boolean updatingFromModel = false;

    public SongTranspositionView() {
        setText("Transpozycja");
        setExpanded(false);
        setCollapsible(true);
        getStyleClass().add("inspector-pane");

        buildContent();
        bindActions();
        setScoreAvailable(false);
    }

    public void setOnAction(Consumer<SongTranspositionAction> onAction) {
        this.onAction = onAction;
    }

    public void setScoreAvailable(boolean available) {
        content.setDisable(!available);
        if (!available) {
            setValues("—", false, null, false, null);
        }
    }

    public void setValues(
            String defaultKey,
            boolean maxUpEnabled,
            Integer maxUpSemitones,
            boolean maxDownEnabled,
            Integer maxDownSemitones
    ) {
        updatingFromModel = true;
        try {
            defaultKeyLabel.setText(defaultKey != null && !defaultKey.isBlank() ? defaultKey : "—");

            maxUpCheck.setSelected(maxUpEnabled);
            maxUpValueLabel.setText(maxUpSemitones != null ? maxUpSemitones + " półt." : "—");
            setMaxUpControlsEnabled(maxUpEnabled);

            maxDownCheck.setSelected(maxDownEnabled);
            maxDownValueLabel.setText(maxDownSemitones != null ? maxDownSemitones + " półt." : "—");
            setMaxDownControlsEnabled(maxDownEnabled);
        } finally {
            updatingFromModel = false;
        }
    }

    private void buildContent() {
        content.setPadding(new Insets(8, 6, 8, 6));
        content.getStyleClass().add("song-transposition-content");

        Label keyTitle = new Label("Tonacja domyślna");
        keyTitle.getStyleClass().add("song-info-label");

        prevKeyBtn.getStyleClass().addAll("transposition-step-btn", "key-step-btn");
        nextKeyBtn.getStyleClass().addAll("transposition-step-btn", "key-step-btn");

        defaultKeyLabel.getStyleClass().add("transposition-key-label");
        defaultKeyLabel.setMaxWidth(Double.MAX_VALUE);
        defaultKeyLabel.setAlignment(Pos.CENTER);
        HBox.setHgrow(defaultKeyLabel, Priority.ALWAYS);

        HBox keyRow = new HBox(6, prevKeyBtn, defaultKeyLabel, nextKeyBtn);
        keyRow.setAlignment(Pos.CENTER);

        Label sectionTitle = new Label("Transpozycja");
        sectionTitle.getStyleClass().add("song-info-label");

        HBox maxUpRow = createLimitRow(
                maxUpCheck, maxUpValueLabel, maxUpMinusBtn, maxUpPlusBtn
        );
        HBox maxDownRow = createLimitRow(
                maxDownCheck, maxDownValueLabel, maxDownMinusBtn, maxDownPlusBtn
        );

        content.getChildren().addAll(keyTitle, keyRow, sectionTitle, maxUpRow, maxDownRow);
        setContent(content);
    }

    private HBox createLimitRow(CheckBox checkBox, Label valueLabel, Button minusBtn, Button plusBtn) {
        checkBox.getStyleClass().add("transposition-checkbox");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        valueLabel.getStyleClass().add("transposition-value-label");
        minusBtn.getStyleClass().addAll("transposition-step-btn", "minus-btn");
        plusBtn.getStyleClass().addAll("transposition-step-btn", "plus-btn");

        HBox row = new HBox(6, checkBox, spacer, valueLabel, minusBtn, plusBtn);
        row.setAlignment(Pos.CENTER_LEFT);
        return row;
    }

    private void bindActions() {
        prevKeyBtn.setOnAction(e -> emit(SongTranspositionAction.PREV_DEFAULT_KEY));
        nextKeyBtn.setOnAction(e -> emit(SongTranspositionAction.NEXT_DEFAULT_KEY));

        maxUpCheck.selectedProperty().addListener((obs, oldV, newV) -> {
            boolean enabled = Boolean.TRUE.equals(newV);
            setMaxUpControlsEnabled(enabled);
            if (!updatingFromModel) {
                emit(SongTranspositionAction.MAX_UP_TOGGLED);
            }
        });
        maxUpMinusBtn.setOnAction(e -> emit(SongTranspositionAction.MAX_UP_DECREMENT));
        maxUpPlusBtn.setOnAction(e -> emit(SongTranspositionAction.MAX_UP_INCREMENT));

        maxDownCheck.selectedProperty().addListener((obs, oldV, newV) -> {
            boolean enabled = Boolean.TRUE.equals(newV);
            setMaxDownControlsEnabled(enabled);
            if (!updatingFromModel) {
                emit(SongTranspositionAction.MAX_DOWN_TOGGLED);
            }
        });
        maxDownMinusBtn.setOnAction(e -> emit(SongTranspositionAction.MAX_DOWN_DECREMENT));
        maxDownPlusBtn.setOnAction(e -> emit(SongTranspositionAction.MAX_DOWN_INCREMENT));
    }

    private void emit(SongTranspositionAction action) {
        if (!updatingFromModel && onAction != null) {
            onAction.accept(action);
        }
    }

    private void setMaxUpControlsEnabled(boolean enabled) {
        maxUpMinusBtn.setDisable(!enabled);
        maxUpPlusBtn.setDisable(!enabled);
    }

    private void setMaxDownControlsEnabled(boolean enabled) {
        maxDownMinusBtn.setDisable(!enabled);
        maxDownPlusBtn.setDisable(!enabled);
    }
}