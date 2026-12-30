package org.example.musicscorebuilder.mainwindow.right.fileexplorer.tree;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TreeItem;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.stream.Stream;

public class LazyFileTreeItem extends TreeItem<Path> {

    private boolean isFirstTimeChildren = true;
    private boolean isFirstTimeLeaf = true;
    private boolean isLeaf;

    public LazyFileTreeItem(Path path) {
        super(path);
    }

    @Override
    public ObservableList<TreeItem<Path>> getChildren() {
        if (isFirstTimeChildren) {
            isFirstTimeChildren = false;
            super.getChildren().setAll(buildChildren(this));
        }
        return super.getChildren();
    }

    @Override
    public boolean isLeaf() {
        if (isFirstTimeLeaf) {
            isFirstTimeLeaf = false;
            Path path = getValue();
            isLeaf = !Files.isDirectory(path);
        }
        return isLeaf;
    }

    private ObservableList<TreeItem<Path>> buildChildren(TreeItem<Path> treeItem) {
        Path path = treeItem.getValue();
        if (path == null || !Files.isDirectory(path)) {
            return FXCollections.emptyObservableList();
        }

        ObservableList<TreeItem<Path>> children = FXCollections.observableArrayList();
        try (Stream<Path> stream = Files.list(path)) {
            stream
                    .sorted(Comparator
                            .comparing((Path p) -> !Files.isDirectory(p))
                            .thenComparing(p -> p.getFileName().toString().toLowerCase()))
                    .forEach(child -> children.add(new LazyFileTreeItem(child)));
        } catch (IOException e) {
            // brak dostępu do katalogu systemowego — zwracamy pustą listę
        }
        return children;
    }
}