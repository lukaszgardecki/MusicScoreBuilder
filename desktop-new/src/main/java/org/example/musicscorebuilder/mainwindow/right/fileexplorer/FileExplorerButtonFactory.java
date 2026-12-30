package org.example.musicscorebuilder.mainwindow.right.fileexplorer;

import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Tooltip;

public final class FileExplorerButtonFactory {

    private FileExplorerButtonFactory() {}

    public static Button createOpenFolderButton() {
        Button button = new Button("Otwórz folder śpiewnika");
        button.setMaxWidth(Double.MAX_VALUE);
        button.setFocusTraversable(false);
        button.getStyleClass().add("explorer-open-button");
        return button;
    }

    public static Button createNewFolderButton() {
        return createActionButton(FileExplorerIcons.newFolder(), "Nowy folder", "action-folder");
    }

    public static Button createNewFileButton() {
        return createActionButton(FileExplorerIcons.newFile(), "Nowa pieśń", "action-file");
    }

    public static Button createDeleteButton() {
        return createActionButton(FileExplorerIcons.delete(), "Usuń zaznaczony element", "action-delete");
    }

    private static Button createActionButton(Node icon, String tooltipText, String extraStyleClass) {
        Button button = new Button();
        button.setGraphic(icon);
        button.setTooltip(new Tooltip(tooltipText));
        button.setFocusTraversable(false);
        button.getStyleClass().addAll("explorer-icon-button", extraStyleClass);
        return button;
    }
}