package org.example.musicscorebuilder.components.dialog;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.VBox;

import java.util.List;
import java.util.Optional;

class CustomChoiceDialog<T> extends BaseCustomDialog<CustomChoiceDialog<T>, T> {
    private final ComboBox<T> comboBox = new ComboBox<>();
    private ButtonType confirmButtonType;
    private ButtonType cancelButtonType;

    CustomChoiceDialog() {
        super(460);
        dialogPane.getButtonTypes().clear();

        comboBox.setMaxWidth(Double.MAX_VALUE);
        comboBox.getStyleClass().add("dialog-choice-box");

        VBox extra = new VBox(comboBox);
        extra.setPadding(new Insets(4, 0, 0, 0));
        textContainer.getChildren().add(extra);

        dialog.setResultConverter(buttonType -> {
            if (buttonType != null && buttonType.equals(confirmButtonType)) {
                return comboBox.getValue();
            }
            return null;
        });
    }

    CustomChoiceDialog<T> setItems(List<T> items) {
        comboBox.setItems(FXCollections.observableArrayList(items != null ? items : List.of()));
        if (!comboBox.getItems().isEmpty()) {
            comboBox.getSelectionModel().selectFirst();
        }
        return this;
    }

    CustomChoiceDialog<T> setConfirmButton(String label, String styleClass) {
        if (confirmButtonType != null) {
            dialogPane.getButtonTypes().remove(confirmButtonType);
        }
        confirmButtonType = new ButtonType(label, ButtonBar.ButtonData.OK_DONE);
        dialogPane.getButtonTypes().add(confirmButtonType);
        markAsPrimary(confirmButtonType);
        if (styleClass != null && !styleClass.isBlank()) {
            var node = dialogPane.lookupButton(confirmButtonType);
            if (node != null) {
                node.getStyleClass().add(styleClass);
            }
        }
        return this;
    }

    CustomChoiceDialog<T> setCancelButton(String label, String styleClass) {
        if (cancelButtonType != null) {
            dialogPane.getButtonTypes().remove(cancelButtonType);
        }
        cancelButtonType = new ButtonType(label, ButtonBar.ButtonData.CANCEL_CLOSE);
        dialogPane.getButtonTypes().add(cancelButtonType);
        if (styleClass != null && !styleClass.isBlank()) {
            var node = dialogPane.lookupButton(cancelButtonType);
            if (node != null) {
                node.getStyleClass().add(styleClass);
            }
        }
        return this;
    }

    Optional<T> showAndWait() {
        return dialog.showAndWait();
    }
}