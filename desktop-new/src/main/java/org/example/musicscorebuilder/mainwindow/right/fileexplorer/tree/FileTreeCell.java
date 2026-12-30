package org.example.musicscorebuilder.mainwindow.right.fileexplorer.tree;

import javafx.scene.Node;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.TreeCell;
import org.example.musicscorebuilder.mainwindow.right.fileexplorer.FileExplorerIcons;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.Predicate;

public class FileTreeCell extends TreeCell<Path> {
    private static final String CUT_STYLE_CLASS = "cut-item";

    private final Node folderIcon = FileExplorerIcons.folder();
    private final Node fileIcon = FileExplorerIcons.file();
    private final Predicate<Path> isCutPredicate;

    public FileTreeCell(ContextMenu contextMenu, Predicate<Path> isCutPredicate) {
        this.isCutPredicate = isCutPredicate;

        setOnContextMenuRequested(event -> {
            if (isEmpty() || getItem() == null) {
                contextMenu.hide();
                event.consume();
                return;
            }
            contextMenu.show(this, event.getScreenX(), event.getScreenY());
            event.consume();
        });
    }

    @Override
    protected void updateItem(Path item, boolean empty) {
        super.updateItem(item, empty);
        FileTreeDragAndDrop.clearDropStyles(this);

        if (empty || item == null) {
            setText(null);
            setGraphic(null);
            setContextMenu(null);
            setOpacity(1.0);
            getStyleClass().remove(CUT_STYLE_CLASS);
            return;
        }

        Path name = item.getFileName();
        setText(name != null ? name.toString() : item.toString());
        setGraphic(Files.isDirectory(item) ? folderIcon : fileIcon);
        setContextMenu(null);

        boolean isCut = isCutPredicate.test(item);
        setOpacity(isCut ? 0.45 : 1.0);
        if (isCut) {
            if (!getStyleClass().contains(CUT_STYLE_CLASS)) {
                getStyleClass().add(CUT_STYLE_CLASS);
            }
        } else {
            getStyleClass().remove(CUT_STYLE_CLASS);
        }
    }
}