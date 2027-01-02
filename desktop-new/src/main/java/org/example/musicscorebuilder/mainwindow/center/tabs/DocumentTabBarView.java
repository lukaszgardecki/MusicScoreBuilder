package org.example.musicscorebuilder.mainwindow.center.tabs;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.shape.SVGPath;

import java.nio.file.Path;
import java.util.List;
import java.util.function.Consumer;

public class DocumentTabBarView extends ScrollPane {
    private final HBox tabBar = new HBox();
    private Consumer<Path> onTabSelected = p -> {};
    private Consumer<Path> onTabClosed = p -> {};

    public DocumentTabBarView() {
        tabBar.setAlignment(Pos.CENTER_LEFT);
        tabBar.getStyleClass().add("document-tab-bar");

        setContent(tabBar);
        setFitToHeight(true);
        setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        setPannable(true);
        getStyleClass().add("document-tab-bar-scroll");

        setMinHeight(28);
        setPrefHeight(28);
        setMaxHeight(28);

        setVisible(false);
        setManaged(false);
    }

    public void setOnTabSelected(Consumer<Path> onTabSelected) {
        this.onTabSelected = onTabSelected != null ? onTabSelected : p -> {};
    }

    public void setOnTabClosed(Consumer<Path> onTabClosed) {
        this.onTabClosed = onTabClosed != null ? onTabClosed : p -> {};
    }

    public void updateTabs(List<TabItem> tabs, Path activePath) {
        tabBar.getChildren().clear();

        boolean hasTabs = tabs != null && !tabs.isEmpty();
        setVisible(hasTabs);
        setManaged(hasTabs);

        if (!hasTabs) {
            return;
        }

        for (TabItem item : tabs) {
            boolean isActive = item.path().equals(activePath);
            tabBar.getChildren().add(createTabNode(item, isActive));
        }
    }

    private HBox createTabNode(TabItem item, boolean isActive) {
        String displayTitle = item.dirty() ? "• " + item.title() : item.title();
        Label titleLabel = new Label(displayTitle);
        titleLabel.getStyleClass().add("document-tab-title");
        if (item.dirty()) {
            titleLabel.getStyleClass().add("dirty");
        }

        SVGPath closeIcon = new SVGPath();
        closeIcon.setContent("M0,0 L8,8 M8,0 L0,8");
        closeIcon.getStyleClass().add("document-tab-close-icon");

        Button closeButton = new Button();
        closeButton.setGraphic(closeIcon);
        closeButton.setFocusTraversable(false);
        closeButton.getStyleClass().remove("button");
        closeButton.getStyleClass().add("document-tab-close");
        closeButton.setOnAction(e -> {
            e.consume();
            onTabClosed.accept(item.path());
        });

        HBox tab = new HBox(6, titleLabel, closeButton);
        tab.setAlignment(Pos.CENTER_LEFT);
        tab.getStyleClass().add("document-tab");
        if (isActive) {
            tab.getStyleClass().add("active");
        }

        tab.setOnMouseClicked(e -> {
            if (!isActive) {
                onTabSelected.accept(item.path());
            }
        });

        return tab;
    }

    public record TabItem(Path path, String title, boolean dirty) {}
}