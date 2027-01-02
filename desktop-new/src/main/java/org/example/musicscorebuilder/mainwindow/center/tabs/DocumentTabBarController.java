package org.example.musicscorebuilder.mainwindow.center.tabs;

import org.example.musicscorebuilder.EditorContext;
import org.example.musicscorebuilder.OpenDocument;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class DocumentTabBarController {
    private final DocumentTabBarView view;
    private final EditorContext context;
    private final Map<Path, OpenDocument> openTabs = new LinkedHashMap<>();
    private Runnable onCleared = () -> {};
    private Consumer<OpenDocument> onBeforeSwitch = doc -> {};
    private boolean updatingFromTab = false;

    public DocumentTabBarController(DocumentTabBarView view, EditorContext context) {
        this.view = view;
        this.context = context;

        view.setOnTabSelected(this::selectTab);
        view.setOnTabClosed(this::closeTab);
        context.addHistoryListener(this::refreshTabs);

        context.currentFileProperty().addListener((obs, oldPath, newPath) -> {
            if (updatingFromTab) return;
            if (newPath != null && context.getScore() != null) {
                OpenDocument active = context.getActiveDocument();
                if (active != null && newPath.equals(active.getFile())) {
                    openTabs.put(newPath, active);
                } else {
                    openTabs.computeIfAbsent(newPath, p -> new OpenDocument(p, context.getScore()));
                }
                refreshTabs();
            } else if (newPath == null && oldPath != null) {
                openTabs.remove(oldPath);
                refreshTabs();
                if (openTabs.isEmpty()) {
                    onCleared.run();
                }
            }
        });

        context.scoreProperty().addListener((obs, oldScore, newScore) -> {
            if (updatingFromTab) return;
            if (newScore == null) {
                Path currentFile = context.getCurrentFile();
                if (currentFile != null) {
                    openTabs.remove(currentFile);
                }
                refreshTabs();
                if (openTabs.isEmpty()) {
                    onCleared.run();
                }
            }
        });
    }

    public void setOnCleared(Runnable onCleared) {
        this.onCleared = onCleared != null ? onCleared : () -> {};
    }

    public void setOnBeforeSwitch(Consumer<OpenDocument> onBeforeSwitch) {
        this.onBeforeSwitch = onBeforeSwitch != null ? onBeforeSwitch : doc -> {};
    }

    public void closeTabsUnder(Path target) {
        if (target == null) return;

        List<Path> toClose = openTabs.keySet().stream()
                .filter(path -> path.startsWith(target))
                .toList();

        for (Path path : toClose) {
            closeTab(path);
        }
    }

    private void selectTab(Path path) {
        OpenDocument doc = openTabs.get(path);
        if (doc == null) return;

        OpenDocument previous = context.getActiveDocument();
        if (previous != null) {
            onBeforeSwitch.accept(previous);
        }

        updatingFromTab = true;
        try {
            context.switchToDocument(doc);
            refreshTabs();
        } finally {
            updatingFromTab = false;
        }
    }

    public void closeTab(Path path) {
        if (!openTabs.containsKey(path)) return;

        List<Path> keys = new ArrayList<>(openTabs.keySet());
        int index = keys.indexOf(path);
        openTabs.remove(path);
        context.closeDocument(path);

        if (path.equals(context.getCurrentFile())) {
            if (openTabs.isEmpty()) {
                updatingFromTab = true;
                try {
                    context.switchToDocument(null);
                } finally {
                    updatingFromTab = false;
                }
                onCleared.run();
            } else {
                int nextIndex = Math.min(index, openTabs.size() - 1);
                Path nextPath = new ArrayList<>(openTabs.keySet()).get(nextIndex);
                selectTab(nextPath);
                return;
            }
        }

        refreshTabs();
    }

    private void refreshTabs() {
        List<DocumentTabBarView.TabItem> items = openTabs.values().stream()
                .map(doc -> new DocumentTabBarView.TabItem(
                        doc.getFile(),
                        formatTabTitle(doc.getFile()),
                        doc.isDirty()
                ))
                .toList();
        view.updateTabs(items, context.getCurrentFile());
    }

    private String formatTabTitle(Path path) {
        String name = path.getFileName().toString();
        if (name.toLowerCase().endsWith(".json.gz")) {
            return name.substring(0, name.length() - ".json.gz".length());
        }
        if (name.toLowerCase().endsWith(".json")) {
            return name.substring(0, name.length() - ".json".length());
        }
        return name;
    }
}