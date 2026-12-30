package org.example.musicscorebuilder.mainwindow.right.fileexplorer.tree;

import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeView;

import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;

public final class TreeViewPathHelper {

    private TreeViewPathHelper() {}

    public static Set<Path> getExpandedPaths(TreeView<Path> tree) {
        Set<Path> expanded = new HashSet<>();
        collectExpanded(tree.getRoot(), expanded);
        return expanded;
    }

    public static void restoreExpandedPaths(TreeView<Path> tree, Set<Path> expandedPaths) {
        if (expandedPaths == null || expandedPaths.isEmpty()) return;
        restoreExpanded(tree.getRoot(), expandedPaths);
    }

    public static void selectPath(TreeView<Path> tree, Path targetPath) {
        if (targetPath == null) return;
        TreeItem<Path> found = findTreeItem(tree.getRoot(), targetPath);
        if (found != null) {
            tree.getSelectionModel().clearSelection();
            tree.getSelectionModel().select(found);
            int row = tree.getRow(found);
            if (row >= 0) {
                tree.scrollTo(row);
            }
        }
    }

    private static void collectExpanded(TreeItem<Path> item, Set<Path> expanded) {
        if (item == null || item.getValue() == null) return;
        if (item.isExpanded()) {
            expanded.add(item.getValue());
            for (TreeItem<Path> child : item.getChildren()) {
                collectExpanded(child, expanded);
            }
        }
    }

    private static void restoreExpanded(TreeItem<Path> item, Set<Path> expandedPaths) {
        if (item == null || item.getValue() == null) return;
        if (expandedPaths.contains(item.getValue())) {
            item.setExpanded(true);
            for (TreeItem<Path> child : item.getChildren()) {
                restoreExpanded(child, expandedPaths);
            }
        }
    }

    private static TreeItem<Path> findTreeItem(TreeItem<Path> current, Path target) {
        if (current == null || current.getValue() == null) return null;
        if (current.getValue().equals(target)) return current;
        if (current.isExpanded()) {
            for (TreeItem<Path> child : current.getChildren()) {
                TreeItem<Path> result = findTreeItem(child, target);
                if (result != null) return result;
            }
        }
        return null;
    }
}