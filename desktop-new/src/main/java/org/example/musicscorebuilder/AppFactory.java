package org.example.musicscorebuilder;

import org.example.musicscorebuilder.controller.*;
import org.example.musicscorebuilder.ui.*;

public class AppFactory {

    private AppFactory() {}

    public static AppComponents createAppComponents() {
        EditorContext context = new EditorContext();

        ToolbarView toolbarView = new ToolbarView();
        MenuBarView menuBarView = new MenuBarView();
        TopBarView topView = new TopBarView(menuBarView, toolbarView);
        LeftSidebarView leftView = new LeftSidebarView();
        CenterAreaView centerView = new CenterAreaView();
        RightSidebarView rightView = new RightSidebarView();
        BottomBarView bottomView = new BottomBarView();

        MenuBarController menuBarController = new MenuBarController(menuBarView, context);
        ToolbarController toolbarController = new ToolbarController(toolbarView, context);
        TopBarController topController = new TopBarController(topView, menuBarController, toolbarController);
        LeftSidebarController leftController = new LeftSidebarController(leftView);
        CenterAreaController centerController = new CenterAreaController(centerView);
        RightSidebarController rightController = new RightSidebarController(rightView);
        BottomBarController bottomController = new BottomBarController(bottomView);

        return new AppComponents(
                new MainController(topController, leftController, centerController, rightController, bottomController),
                new MainWindow(topView, leftView, centerView, rightView, bottomView)
        );
    }
}
