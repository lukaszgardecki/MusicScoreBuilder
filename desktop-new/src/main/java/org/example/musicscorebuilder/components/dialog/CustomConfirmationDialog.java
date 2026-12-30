package org.example.musicscorebuilder.components.dialog;

import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;

import java.util.Optional;

public class CustomConfirmationDialog extends BaseCustomDialog<CustomConfirmationDialog, ButtonType> {

    private static final String WARNING_SVG =
            "M12 2C11.3 2 10.6 2.4 10.2 3.1L1.4 18.3C0.6 19.7 1.6 21.5 3.2 21.5H20.8C22.4 21.5 23.4 19.7 22.6 18.3L13.8 3.1C13.4 2.4 12.7 2 12 2ZM12 4.5L20.8 19.5H3.2L12 4.5ZM11 9V14H13V9H11ZM11 16V18H13V16H11Z";

    private ButtonType confirmBtnType;
    private ButtonType denyBtnType;
    private ButtonType cancelBtnType;

    private Runnable onConfirmAction;
    private Runnable onDenyAction;
    private Runnable onCancelAction;

    CustomConfirmationDialog() {
        super(520);
        setIconSvg(WARNING_SVG, "#1e293b");
    }

    public CustomConfirmationDialog setConfirmButton(String label, Runnable action) {
        this.confirmBtnType = new ButtonType(label, ButtonBar.ButtonData.OK_DONE);
        this.onConfirmAction = action;
        return this;
    }

    public CustomConfirmationDialog setDenyButton(String label, Runnable action) {
        this.denyBtnType = new ButtonType(label, ButtonBar.ButtonData.NO);
        this.onDenyAction = action;
        return this;
    }

    public CustomConfirmationDialog setCancelButton(String label, Runnable action) {
        this.cancelBtnType = new ButtonType(label, ButtonBar.ButtonData.CANCEL_CLOSE);
        this.onCancelAction = action;
        return this;
    }

    public Optional<ButtonType> showAndWait() {
        dialogPane.getButtonTypes().clear();
        if (confirmBtnType != null) dialogPane.getButtonTypes().add(confirmBtnType);
        if (denyBtnType != null) dialogPane.getButtonTypes().add(denyBtnType);
        if (cancelBtnType != null) dialogPane.getButtonTypes().add(cancelBtnType);

        markAsPrimary(confirmBtnType);

        Optional<ButtonType> result = dialog.showAndWait();
        if (result.isPresent()) {
            ButtonType response = result.get();
            if (response == confirmBtnType && onConfirmAction != null) {
                onConfirmAction.run();
            } else if (response == denyBtnType && onDenyAction != null) {
                onDenyAction.run();
            } else if (response == cancelBtnType && onCancelAction != null) {
                onCancelAction.run();
            }
        } else if (cancelBtnType != null && onCancelAction != null) {
            onCancelAction.run();
        }
        return result;
    }
}