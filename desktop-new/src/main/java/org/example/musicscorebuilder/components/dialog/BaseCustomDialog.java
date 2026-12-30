package org.example.musicscorebuilder.components.dialog;

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.SVGPath;
import javafx.stage.Window;

import java.util.Collection;
import java.util.List;

public abstract class BaseCustomDialog<T extends BaseCustomDialog<T, R>, R> {

    protected final Dialog<R> dialog = new Dialog<>();
    protected final DialogPane dialogPane = dialog.getDialogPane();
    protected final Label headerLabel = new Label();
    protected final Label contentLabel = new Label();
    protected final SVGPath iconPath = new SVGPath();
    protected final VBox textContainer;

    protected BaseCustomDialog(double prefWidth) {
        headerLabel.setWrapText(true);
        headerLabel.setMaxWidth(prefWidth - 100);
        headerLabel.getStyleClass().add("alert-header-text");

        contentLabel.setWrapText(true);
        contentLabel.setMaxWidth(prefWidth - 100);
        contentLabel.getStyleClass().add("alert-content-text");
        contentLabel.setVisible(false);
        contentLabel.setManaged(false);

        iconPath.setScaleX(1.5);
        iconPath.setScaleY(1.5);
        iconPath.getStyleClass().add("dialog-icon");

        StackPane iconContainer = new StackPane(iconPath);
        iconContainer.setPadding(new Insets(5, 10, 0, 0));

        textContainer = new VBox(8, headerLabel, contentLabel);
        HBox.setHgrow(textContainer, Priority.ALWAYS);

        HBox rootContent = new HBox(18, iconContainer, textContainer);
        rootContent.setPadding(new Insets(5, 0, 5, 0));

        dialogPane.getStyleClass().add("custom-alert");
        dialogPane.setPrefWidth(prefWidth);
        dialogPane.setContent(rootContent);
    }

    @SuppressWarnings("unchecked")
    protected T self() {
        return (T) this;
    }

    public T setOwner(Window owner) {
        if (owner != null) {
            dialog.initOwner(owner);
        }
        return self();
    }

    public T setTitle(String title) {
        dialog.setTitle(title);
        return self();
    }

    public T setHeader(String headerText) {
        headerLabel.setText(headerText);
        return self();
    }

    public T setContent(String contentText) {
        if (contentText == null || contentText.isBlank()) {
            contentLabel.setVisible(false);
            contentLabel.setManaged(false);
        } else {
            contentLabel.setText(contentText);
            contentLabel.setVisible(true);
            contentLabel.setManaged(true);
        }
        return self();
    }

    public T setIconSvg(String svgContent, String fillColor) {
        iconPath.setContent(svgContent);
        if (fillColor != null && !fillColor.isBlank()) {
            iconPath.setStyle("-fx-fill: " + fillColor + ";");
        }
        return self();
    }

    public T setStylesheets(Collection<String> stylesheets) {
        if (stylesheets != null && !stylesheets.isEmpty()) {
            List<String> valid = stylesheets.stream()
                    .filter(s -> s != null && !s.isBlank())
                    .toList();
            dialogPane.getStylesheets().addAll(valid);
        }
        return self();
    }

    protected void markAsPrimary(ButtonType buttonType) {
        if (buttonType == null) {
            return;
        }
        Node buttonNode = dialogPane.lookupButton(buttonType);
        if (buttonNode != null) {
            buttonNode.getStyleClass().add("primary-button");
        }
    }
}