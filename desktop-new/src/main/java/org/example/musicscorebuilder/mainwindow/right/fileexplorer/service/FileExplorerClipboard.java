package org.example.musicscorebuilder.mainwindow.right.fileexplorer.service;

import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FileExplorerClipboard {
    private List<Path> paths = List.of();
    private boolean cutOperation = false;

    public void copy(List<Path> selected) {
        this.paths = List.copyOf(selected);
        this.cutOperation = false;
    }

    public void cut(List<Path> selected) {
        this.paths = List.copyOf(selected);
        this.cutOperation = true;
    }

    public void clear() {
        this.paths = List.of();
        this.cutOperation = false;
    }

    public boolean isEmpty() {
        return paths.isEmpty();
    }

    public boolean isCut() {
        return cutOperation;
    }

    public List<Path> getPaths() {
        return paths;
    }

    public Set<Path> getCutPaths() {
        return cutOperation ? new HashSet<>(paths) : Set.of();
    }
}