package org.example.musicscorebuilder.mainwindow.top.menu;

import javafx.scene.Node;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.SeparatorMenuItem;
import javafx.scene.input.KeyCombination;

import java.util.function.Consumer;

public class MenuBarView extends MenuBar {
    private Consumer<MenuAction> onAction;
    private MenuItem undoItem;
    private MenuItem redoItem;

    public MenuBarView() {
        getMenus().addAll(
                createFileMenu(),
                createEditMenu(),
                new Menu("Widok"),
                new Menu("Pomoc")
        );
    }

    public void setOnAction(Consumer<MenuAction> onAction) {
        this.onAction = onAction;
    }

    public void updateUndoRedo(boolean canUndo, boolean canRedo) {
        undoItem.setDisable(!canUndo);
        redoItem.setDisable(!canRedo);
    }

    private Menu createFileMenu() {
        Menu fileMenu = new Menu("Plik");
        fileMenu.getItems().addAll(
                createItem(MenuAction.NEW),
                createItem(MenuAction.OPEN),
                createRecentMenu(),
                new SeparatorMenuItem(),
                createItem(MenuAction.CLOSE),
                createItem(MenuAction.SAVE),
                createItem(MenuAction.SAVE_AS),
                createItem(MenuAction.SAVE_COPY),
                new SeparatorMenuItem(),
                createItem(MenuAction.IMPORT_PDF),
                createItem(MenuAction.EXPORT),
                new SeparatorMenuItem(),
                createItem(MenuAction.PROJECT_PROPERTIES),
                new SeparatorMenuItem(),
                createItem(MenuAction.PRINT),
                createItem(MenuAction.EXIT)
        );
        return fileMenu;
    }

    private Menu createRecentMenu() {
        Menu recentMenu = new Menu("O_twórz ostatnie");
        MenuItem noRecentItem = new MenuItem("Brak ostatnich plików");
        noRecentItem.setDisable(true);
        recentMenu.getItems().add(noRecentItem);
        return recentMenu;
    }

    private Menu createEditMenu() {
        Menu editMenu = new Menu("Edytuj");
        undoItem = createItem(MenuAction.UNDO);
        redoItem = createItem(MenuAction.REDO);

        editMenu.getItems().addAll(undoItem, redoItem);
        return editMenu;
    }

    private MenuItem createItem(MenuAction action) {
        MenuItem item = new MenuItem(action.getText());
        String accelerator = action.getAccelerator();

        item.setOnAction(e -> {
            if (onAction != null) {
                onAction.accept(action);
            }
        });

        if (accelerator != null) {
            item.setAccelerator(KeyCombination.keyCombination(accelerator));
        }

        Node icon = action.createIcon();
        if (icon != null) {
            item.setGraphic(icon);
        }

        return item;
    }
}
