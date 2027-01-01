package org.example.musicscorebuilder.mainwindow.right.songinspector.songmode;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TitledPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Window;
import org.example.musicscorebuilder.music.ScoreModeType;
import org.example.musicscorebuilder.components.dialog.DialogFactory;
import org.example.musicscorebuilder.components.dialog.DialogIcons;

import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

public class SongModeView extends TitledPane {
    private final VBox content = new VBox(8);
    private final Button addBtn = new Button();
    private final Button removeBtn = new Button();
    private final ObservableList<ScoreModeType> modes = FXCollections.observableArrayList();
    private final ListView<ScoreModeType> modeListView = new ListView<>(modes);

    private Consumer<SongModeAction> onAction;
    private boolean updatingFromModel = false;

    public SongModeView() {
        setText("Tryb piosenki");
        setExpanded(false);
        setCollapsible(true);
        getStyleClass().add("inspector-pane");

        buildContent();
        bindActions();
        setScoreAvailable(false);
    }

    public void setOnAction(Consumer<SongModeAction> onAction) {
        this.onAction = onAction;
    }

    public void setScoreAvailable(boolean available) {
        content.setDisable(!available);
        if (!available) {
            setAddEnabled(false);
            setRemoveEnabled(false);
            setModes(List.of(), null);
        }
    }

    public void setAddEnabled(boolean enabled) {
        addBtn.setDisable(!enabled);
    }

    public void setRemoveEnabled(boolean enabled) {
        removeBtn.setDisable(!enabled);
    }

    public void setModes(List<ScoreModeType> items, ScoreModeType selected) {
        updatingFromModel = true;
        try {
            modes.setAll(items != null ? items : List.of());
            if (selected != null && modes.contains(selected)) {
                modeListView.getSelectionModel().select(selected);
            } else {
                modeListView.getSelectionModel().clearSelection();
            }
        } finally {
            updatingFromModel = false;
        }
    }

    public ScoreModeType getSelectedMode() {
        return modeListView.getSelectionModel().getSelectedItem();
    }

    public Optional<ScoreModeType> showAddModeDialog(List<ScoreModeType> availableTypes) {
        return DialogFactory.showAddScoreModeDialog(getOwnerWindow(), availableTypes);
    }

    public boolean showConfirmRemoveDialog(ScoreModeType mode) {
        return DialogFactory.showRemoveScoreModeConfirmation(getOwnerWindow(), mode);
    }

    private Window getOwnerWindow() {
        return getScene() != null ? getScene().getWindow() : null;
    }

    private void buildContent() {
        content.setPadding(new Insets(8, 6, 8, 6));

        Label label = new Label("Tryby widoku");
        label.getStyleClass().add("song-info-label");

        addBtn.setGraphic(DialogIcons.add());
        removeBtn.setGraphic(DialogIcons.delete());

        addBtn.getStyleClass().addAll("song-mode-action-btn", "plus-btn");
        removeBtn.getStyleClass().addAll("song-mode-action-btn", "mode-remove-btn");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox headerRow = new HBox(6, label, spacer, addBtn, removeBtn);
        headerRow.setAlignment(Pos.CENTER_LEFT);

        modeListView.setPrefHeight(110);
        modeListView.getStyleClass().add("song-mode-list");
        modeListView.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(ScoreModeType item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                    setStyle("-fx-background-color: transparent;");
                } else {
                    setText(item.getLabel());
                    setStyle("");
                }
            }
        });

        content.getChildren().addAll(headerRow, modeListView);
        setContent(content);
    }

    private void bindActions() {
        addBtn.setOnAction(e -> emit(SongModeAction.ADD_MODE_REQUESTED));
        removeBtn.setOnAction(e -> emit(SongModeAction.REMOVE_SELECTED_MODE_REQUESTED));

        modeListView.getSelectionModel().selectedItemProperty().addListener((obs, oldV, newV) -> {
            if (!updatingFromModel) {
                emit(SongModeAction.MODE_SELECTED);
            }
        });
    }

    private void emit(SongModeAction action) {
        if (!updatingFromModel && onAction != null) {
            onAction.accept(action);
        }
    }
}