package org.example.musicscorebuilder.components.contextmenu;

import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;
import javafx.scene.control.SeparatorMenuItem;

import java.nio.file.Path;
import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

public class FileExplorerContextMenu extends ContextMenu {
    private final MenuItem copyItem = AppContextMenuFactory.createItem("Kopiuj", ContextMenuIcons.copy(), "Ctrl+C");
    private final MenuItem cutItem = AppContextMenuFactory.createItem("Wytnij", ContextMenuIcons.cut(), "Ctrl+X");
    private final MenuItem pasteItem = AppContextMenuFactory.createItem("Wklej", ContextMenuIcons.paste(), "Ctrl+V");
    private final MenuItem duplicateItem = AppContextMenuFactory.createItem("Duplikuj", ContextMenuIcons.duplicate(), "Ctrl+D");
    private final MenuItem renameItem = AppContextMenuFactory.createItem("Zmień nazwę", ContextMenuIcons.rename(), "F2");
    private final MenuItem deleteItem = AppContextMenuFactory.createItem("Usuń", ContextMenuIcons.delete(), "Delete");
    private final MenuItem propertiesItem = AppContextMenuFactory.createItem("Właściwości", ContextMenuIcons.properties(), "Alt+Enter");

    private final Supplier<List<Path>> selectedPathsSupplier;
    private BooleanSupplier canPasteSupplier = () -> false;

    FileExplorerContextMenu(Supplier<List<Path>> selectedPathsSupplier) {
        this.selectedPathsSupplier = selectedPathsSupplier;

        getStyleClass().add("explorer-context-menu");
        getItems().addAll(
                copyItem,
                cutItem,
                pasteItem,
                duplicateItem,
                new SeparatorMenuItem(),
                renameItem,
                deleteItem,
                new SeparatorMenuItem(),
                propertiesItem
        );

        setOnShowing(e -> updateItemStates());
    }

    private void updateItemStates() {
        List<Path> selected = selectedPathsSupplier.get();
        boolean hasSelection = !selected.isEmpty();
        boolean singleSelection = selected.size() == 1;

        copyItem.setDisable(!hasSelection);
        cutItem.setDisable(!hasSelection);
        pasteItem.setDisable(!canPasteSupplier.getAsBoolean());
        duplicateItem.setDisable(!hasSelection);
        renameItem.setDisable(!singleSelection);
        deleteItem.setDisable(!hasSelection);
        propertiesItem.setDisable(!singleSelection);
    }

    public void setCanPasteSupplier(BooleanSupplier supplier) {
        this.canPasteSupplier = supplier != null ? supplier : () -> false;
    }

    public void setOnCopy(Runnable action) {
        copyItem.setOnAction(e -> action.run());
    }

    public void setOnCut(Runnable action) {
        cutItem.setOnAction(e -> action.run());
    }

    public void setOnPaste(Runnable action) {
        pasteItem.setOnAction(e -> action.run());
    }

    public void setOnDuplicate(Runnable action) {
        duplicateItem.setOnAction(e -> action.run());
    }

    public void setOnRename(Runnable action) {
        renameItem.setOnAction(e -> action.run());
    }

    public void setOnDelete(Runnable action) {
        deleteItem.setOnAction(e -> action.run());
    }

    public void setOnProperties(Runnable action) {
        propertiesItem.setOnAction(e -> action.run());
    }
}