package org.example.musicscorebuilder.components.contextmenu;

import javafx.scene.Node;
import javafx.scene.control.MenuItem;
import javafx.scene.input.KeyCombination;

import java.nio.file.Path;
import java.util.List;
import java.util.function.Supplier;

public final class AppContextMenuFactory {

    private AppContextMenuFactory() {}

    public static FileExplorerContextMenu createFileExplorerMenu(Supplier<List<Path>> selectedPathsSupplier) {
        return new FileExplorerContextMenu(selectedPathsSupplier);
    }

    public static MenuItem createItem(String text, Node icon, String shortcut) {
        MenuItem item = new MenuItem(text, icon);
        if (shortcut != null && !shortcut.isBlank()) {
            item.setAccelerator(KeyCombination.keyCombination(shortcut));
        }
        return item;
    }
}