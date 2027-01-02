package org.example.musicscorebuilder.mainwindow;

import javafx.scene.Scene;
import org.example.musicscorebuilder.EditorContext;
import org.example.musicscorebuilder.OpenDocument;
import org.example.musicscorebuilder.engine.LayoutEngine;
import org.example.musicscorebuilder.layout.ScoreModeLayout;
import org.example.musicscorebuilder.mainwindow.bottom.BottomBarController;
import org.example.musicscorebuilder.mainwindow.center.CenterAreaController;
import org.example.musicscorebuilder.mainwindow.left.LeftSidebarController;
import org.example.musicscorebuilder.mainwindow.right.RightSidebarController;
import org.example.musicscorebuilder.mainwindow.top.TopBarController;
import org.example.musicscorebuilder.mainwindow.top.menu.MenuAction;
import org.example.musicscorebuilder.music.ScoreMode;

public class MainController {
    private final EditorContext context;
    private final CenterAreaController center;
    private final LayoutEngine layoutEngine = new LayoutEngine();
    private final ShortcutManager shortcutManager;

    public MainController(
            EditorContext context,
            TopBarController top,
            LeftSidebarController left,
            CenterAreaController center,
            RightSidebarController right,
            BottomBarController bottom
    ) {
        this.context = context;
        this.center = center;
        this.shortcutManager = new ShortcutManager(
                () -> top.getMenuBarController().triggerAction(MenuAction.UNDO),
                () -> top.getMenuBarController().triggerAction(MenuAction.REDO)
        );

        top.getMenuBarController().setOnNewFile(
                right.getFileExplorerController()::createNewFile
        );
        top.getMenuBarController().setOnFileSaved(
                right.getFileExplorerController()::refreshCurrentDirectory
        );
        right.getFileExplorerController().setOnPathDeleted(
                center.getTabBarController()::closeTabsUnder
        );

        center.setOnCursorMoved(
                bottom::updateCursorPosition,
                bottom::clearCursorPosition
        );

        context.scoreProperty().addListener((obs, oldScore, newScore) -> {
            if (newScore != null && !newScore.getModes().isEmpty()) {
                showScoreMode(newScore.getModes().get(0));
            }
        });

        if (context.getActiveMode() != null) {
            showScoreMode(context.getActiveMode());
        }
    }

    public void installShortcuts(Scene scene) {
        shortcutManager.installGlobalShortcuts(scene);
    }

    public void showScoreMode(ScoreMode mode) {
        context.setActiveMode(mode);
        ScoreModeLayout layout = layoutEngine.compute(mode, context.getCurrentLayout());
        center.setLayout(layout);

        OpenDocument active = context.getActiveDocument();
        if (active != null && active.getViewportState() != null) {
            center.restoreViewportState(active.getViewportState());
        }
    }
}