package org.example.musicscorebuilder.mainwindow.right.fileexplorer.tree;

import javafx.scene.control.TreeCell;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeView;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.DataFormat;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

public final class FileTreeDragAndDrop {
    private static final DataFormat PATH_LIST_FORMAT = new DataFormat("application/x-file-explorer-paths");
    private static final String DROP_INSIDE = "drop-target-inside";

    private FileTreeDragAndDrop() {
    }

    public static void install(
            TreeCell<Path> cell,
            TreeView<Path> tree,
            Supplier<List<Path>> selectedPathsSupplier,
            Supplier<BiConsumer<List<Path>, Path>> onMoveSupplier
    ) {
        cell.setOnDragDetected(event -> {
            if (cell.isEmpty() || cell.getItem() == null) return;

            TreeItem<Path> root = tree.getRoot();
            Path rootPath = root != null ? root.getValue() : null;

            List<String> dragged = selectedPathsSupplier.get().stream()
                    .filter(p -> !p.equals(rootPath))
                    .map(Path::toString)
                    .toList();

            if (dragged.isEmpty()) return;

            Dragboard db = cell.startDragAndDrop(TransferMode.MOVE);
            ClipboardContent content = new ClipboardContent();
            content.put(PATH_LIST_FORMAT, dragged);
            db.setContent(content);
            event.consume();
        });

        cell.setOnDragOver(event -> {
            Dragboard db = event.getDragboard();
            if (!db.hasContent(PATH_LIST_FORMAT) || cell.isEmpty() || cell.getItem() == null) {
                clearDropStyles(cell);
                return;
            }

            Path item = cell.getItem();
            Path targetDir = Files.isDirectory(item) ? item : item.getParent();
            if (targetDir == null) {
                clearDropStyles(cell);
                return;
            }

            @SuppressWarnings("unchecked")
            List<String> rawPaths = (List<String>) db.getContent(PATH_LIST_FORMAT);
            boolean canMove = rawPaths.stream()
                    .map(Path::of)
                    .anyMatch(src -> !targetDir.equals(src.getParent())
                            && !(Files.isDirectory(src) && targetDir.startsWith(src)));

            if (!canMove) {
                clearDropStyles(cell);
                return;
            }

            if (Files.isDirectory(item) && !cell.getStyleClass().contains(DROP_INSIDE)) {
                cell.getStyleClass().add(DROP_INSIDE);
            }

            event.acceptTransferModes(TransferMode.MOVE);
            event.consume();
        });

        cell.setOnDragExited(event -> {
            clearDropStyles(cell);
            event.consume();
        });

        cell.setOnDragDropped(event -> {
            Dragboard db = event.getDragboard();
            BiConsumer<List<Path>, Path> onMove = onMoveSupplier.get();
            boolean success = false;

            if (db.hasContent(PATH_LIST_FORMAT) && !cell.isEmpty() && cell.getItem() != null && onMove != null) {
                @SuppressWarnings("unchecked")
                List<String> rawPaths = (List<String>) db.getContent(PATH_LIST_FORMAT);
                List<Path> sources = rawPaths.stream().map(Path::of).toList();

                Path item = cell.getItem();
                Path targetDir = Files.isDirectory(item) ? item : item.getParent();

                if (targetDir != null) {
                    onMove.accept(sources, targetDir);
                    success = true;
                }
            }

            clearDropStyles(cell);
            event.setDropCompleted(success);
            event.consume();
        });
    }

    public static void clearDropStyles(TreeCell<?> cell) {
        cell.getStyleClass().remove(DROP_INSIDE);
    }
}