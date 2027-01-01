package org.example.musicscorebuilder.mainwindow.right.fileexplorer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import org.example.musicscorebuilder.components.contextmenu.AppContextMenuFactory;
import org.example.musicscorebuilder.components.contextmenu.FileExplorerContextMenu;
import org.example.musicscorebuilder.mainwindow.right.fileexplorer.tree.FileTreeCell;
import org.example.musicscorebuilder.mainwindow.right.fileexplorer.tree.FileTreeDragAndDrop;
import org.example.musicscorebuilder.mainwindow.right.fileexplorer.tree.OverlayTreeView;
import org.example.musicscorebuilder.mainwindow.right.fileexplorer.tree.TreeViewPathHelper;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

public class FileExplorerView extends VBox {
    private final Button openFolderButton = FileExplorerButtonFactory.createOpenFolderButton();
    private final Label pathLabel = new Label("Nie wybrano folderu");
    private final Button newFolderButton = FileExplorerButtonFactory.createNewFolderButton();
    private final Button newFileButton = FileExplorerButtonFactory.createNewFileButton();
    private final Button deleteButton = FileExplorerButtonFactory.createDeleteButton();
    private final CheckBox showCompressedCheckBox = new CheckBox("Pokaż skompresowane");
    private final TreeView<Path> fileTree = new TreeView<>();

    private final FileExplorerContextMenu contextMenu =
            AppContextMenuFactory.createFileExplorerMenu(this::getSelectedPaths);
    private final Map<KeyCodeCombination, Runnable> shortcuts = new LinkedHashMap<>();
    private BiConsumer<List<Path>, Path> onMovePaths;
    private Set<Path> cutPaths = Set.of();

    public FileExplorerView() {
        setSpacing(6);
        setPadding(new Insets(10, 10, 0, 10));
        getStyleClass().add("right-section");

        Label sectionTitle = new Label("Śpiewnik");
        sectionTitle.getStyleClass().add("section-subtitle-label");

        configurePathLabel();
        HBox headerBar = createHeaderBar();

        showCompressedCheckBox.setFocusTraversable(false);
        showCompressedCheckBox.getStyleClass().add("explorer-checkbox");

        configureFileTree();
        configureShortcuts();

        OverlayTreeView<Path> treeContainer = new OverlayTreeView<>(fileTree);
        VBox.setVgrow(treeContainer, Priority.ALWAYS);

        getChildren().addAll(
                sectionTitle,
                openFolderButton,
                pathLabel,
                headerBar,
                showCompressedCheckBox,
                treeContainer
        );
    }

    public void setCanPasteSupplier(BooleanSupplier supplier) {
        contextMenu.setCanPasteSupplier(supplier);
    }

    public void setOnMovePaths(BiConsumer<List<Path>, Path> action) {
        this.onMovePaths = action;
    }

    public void setCurrentDirectory(Path directory) {
        if (directory == null) {
            pathLabel.setText("Nie wybrano folderu");
            pathLabel.setTooltip(null);
            return;
        }
        String fullPath = directory.toAbsolutePath().toString();
        pathLabel.setText(fullPath);
        pathLabel.setTooltip(new Tooltip(fullPath));
    }

    public void setRootItem(TreeItem<Path> rootItem) {
        fileTree.setRoot(rootItem);
    }

    public Optional<Path> getSelectedPath() {
        TreeItem<Path> selected = fileTree.getSelectionModel().getSelectedItem();
        return selected != null ? Optional.ofNullable(selected.getValue()) : Optional.empty();
    }

    public List<Path> getSelectedPaths() {
        return fileTree.getSelectionModel().getSelectedItems().stream()
                .map(TreeItem::getValue)
                .filter(Objects::nonNull)
                .toList();
    }

    public void setCutPaths(Set<Path> paths) {
        this.cutPaths = paths != null ? Set.copyOf(paths) : Set.of();
        fileTree.refresh();
    }

    public Set<Path> getExpandedPaths() {
        return TreeViewPathHelper.getExpandedPaths(fileTree);
    }

    public void restoreExpandedPaths(Set<Path> expandedPaths) {
        TreeViewPathHelper.restoreExpandedPaths(fileTree, expandedPaths);
    }

    public void selectPath(Path targetPath) {
        TreeViewPathHelper.selectPath(fileTree, targetPath);
    }

    public void setOnOpenFolder(Runnable action) {
        openFolderButton.setOnAction(e -> action.run());
    }

    public void setOnNewFolder(Runnable action) {
        newFolderButton.setOnAction(e -> action.run());
    }

    public void setOnNewFile(Runnable action) {
        newFileButton.setOnAction(e -> action.run());
    }

    public void setOnDelete(Runnable action) {
        deleteButton.setOnAction(e -> action.run());
        contextMenu.setOnDelete(action);
        registerShortcut(KeyCode.DELETE, action);
    }

    public void setOnCopy(Runnable action) {
        contextMenu.setOnCopy(action);
        registerShortcut(KeyCode.C, action, KeyCombination.SHORTCUT_DOWN);
    }

    public void setOnCut(Runnable action) {
        contextMenu.setOnCut(action);
        registerShortcut(KeyCode.X, action, KeyCombination.SHORTCUT_DOWN);
    }

    public void setOnPaste(Runnable action) {
        contextMenu.setOnPaste(action);
        registerShortcut(KeyCode.V, action, KeyCombination.SHORTCUT_DOWN);
    }

    public void setOnDuplicate(Runnable action) {
        contextMenu.setOnDuplicate(action);
        registerShortcut(KeyCode.D, action, KeyCombination.SHORTCUT_DOWN);
    }

    public void setOnRename(Runnable action) {
        contextMenu.setOnRename(action);
        registerShortcut(KeyCode.F2, action);
    }

    public void setOnProperties(Runnable action) {
        contextMenu.setOnProperties(action);
        registerShortcut(KeyCode.ENTER, action, KeyCombination.ALT_DOWN);
    }

    public void setOnEscape(Runnable action) {
        registerShortcut(KeyCode.ESCAPE, action);
    }

    public void setOnShowCompressedChanged(Consumer<Boolean> listener) {
        showCompressedCheckBox.selectedProperty().addListener((obs, oldVal, newVal) -> listener.accept(newVal));
    }

    public void setOnFileDoubleClick(Consumer<Path> action) {
        fileTree.setOnMouseClicked(event -> {
            if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2) {
                TreeItem<Path> selected = fileTree.getSelectionModel().getSelectedItem();
                if (selected != null && selected.getValue() != null && Files.isRegularFile(selected.getValue())) {
                    action.accept(selected.getValue());
                }
            }
        });
    }

    public boolean isShowCompressedSelected() {
        return showCompressedCheckBox.isSelected();
    }

    private void configurePathLabel() {
        pathLabel.setTextOverrun(OverrunStyle.LEADING_ELLIPSIS);
        pathLabel.setMaxWidth(Double.MAX_VALUE);
        pathLabel.getStyleClass().add("explorer-path-label");
    }

    private HBox createHeaderBar() {
        Label filesHeaderLabel = new Label("Pliki śpiewnika");
        filesHeaderLabel.getStyleClass().add("section-subtitle-label");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox headerBar = new HBox(4, filesHeaderLabel, spacer, newFolderButton, newFileButton, deleteButton);
        headerBar.setAlignment(Pos.CENTER_LEFT);
        headerBar.setPadding(new Insets(4, 0, 0, 0));
        return headerBar;
    }

    private void configureFileTree() {
        fileTree.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        fileTree.setShowRoot(true);
        fileTree.setCellFactory(tv -> {
            FileTreeCell cell = new FileTreeCell(contextMenu, this::isPathCut);
            FileTreeDragAndDrop.install(cell, fileTree, this::getSelectedPaths, () -> onMovePaths);
            return cell;
        });
        fileTree.setOnContextMenuRequested(e -> contextMenu.hide());
    }

    private void configureShortcuts() {
        fileTree.addEventHandler(KeyEvent.KEY_PRESSED, event -> {
            for (Map.Entry<KeyCodeCombination, Runnable> entry : shortcuts.entrySet()) {
                if (entry.getKey().match(event)) {
                    entry.getValue().run();
                    event.consume();
                    return;
                }
            }
        });
    }

    private void registerShortcut(KeyCode code, Runnable action, KeyCombination.Modifier... modifiers) {
        shortcuts.put(new KeyCodeCombination(code, modifiers), action);
    }

    private boolean isPathCut(Path item) {
        return item != null && !cutPaths.isEmpty() && cutPaths.stream().anyMatch(item::startsWith);
    }
}