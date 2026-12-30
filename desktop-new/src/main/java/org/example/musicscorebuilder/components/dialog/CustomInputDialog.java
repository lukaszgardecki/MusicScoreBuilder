package org.example.musicscorebuilder.components.dialog;

import javafx.application.Platform;
import javafx.scene.Node;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;

import java.util.Optional;
import java.util.function.Consumer;

public class CustomInputDialog extends BaseCustomDialog<CustomInputDialog, String> {

    private static final String EDIT_SVG =
            "M3 17.25V21h3.75L17.81 9.94l-3.75-3.75L3 17.25zM20.71 7.04c.39-.39.39-1.02 0-1.41l-2.34-2.34c-.39-.39-1.02-.39-1.41 0l-1.83 1.83 3.75 3.75 1.83-1.83z";

    private final TextField inputTextField = new TextField();

    private ButtonType confirmBtnType;
    private ButtonType cancelBtnType;
    private Consumer<String> onConfirmAction;
    private Runnable onCancelAction;

    CustomInputDialog() {
        super(520);
        inputTextField.getStyleClass().add("custom-input-field");
        textContainer.getChildren().add(inputTextField);

        setIconSvg(EDIT_SVG, "#3B82F6");
        setConfirmButton("Zapisz", null);
        setCancelButton("Anuluj", null);
    }

    public CustomInputDialog setDefaultValue(String defaultValue) {
        inputTextField.setText(defaultValue != null ? defaultValue : "");
        return this;
    }

    public CustomInputDialog setPromptText(String promptText) {
        inputTextField.setPromptText(promptText);
        return this;
    }

    public CustomInputDialog setConfirmButton(String label, Consumer<String> action) {
        this.confirmBtnType = new ButtonType(label, ButtonBar.ButtonData.OK_DONE);
        this.onConfirmAction = action;
        return this;
    }

    public CustomInputDialog setCancelButton(String label, Runnable action) {
        this.cancelBtnType = new ButtonType(label, ButtonBar.ButtonData.CANCEL_CLOSE);
        this.onCancelAction = action;
        return this;
    }

    public Optional<String> showAndWait() {
        dialogPane.getButtonTypes().clear();
        if (confirmBtnType != null) dialogPane.getButtonTypes().add(confirmBtnType);
        if (cancelBtnType != null) dialogPane.getButtonTypes().add(cancelBtnType);

        markAsPrimary(confirmBtnType);

        if (confirmBtnType != null) {
            Node confirmBtn = dialogPane.lookupButton(confirmBtnType);
            if (confirmBtn != null) {
                confirmBtn.setDisable(inputTextField.getText().isBlank());
                inputTextField.textProperty().addListener((obs, oldVal, newVal) ->
                        confirmBtn.setDisable(newVal == null || newVal.isBlank()));
            }
        }

        dialog.setResultConverter(buttonType -> {
            if (buttonType != confirmBtnType) {
                return null;
            }
            String trimmed = inputTextField.getText().trim();
            return trimmed.isEmpty() ? null : trimmed;
        });

        Platform.runLater(() -> {
            inputTextField.requestFocus();
            inputTextField.selectAll();
        });

        Optional<String> result = dialog.showAndWait();
        result.ifPresentOrElse(
                text -> {
                    if (onConfirmAction != null) {
                        onConfirmAction.accept(text);
                    }
                },
                () -> {
                    if (onCancelAction != null) {
                        onCancelAction.run();
                    }
                }
        );
        return result;
    }
}