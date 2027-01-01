package org.example.musicscorebuilder;

import org.example.musicscorebuilder.mainwindow.MainController;
import org.example.musicscorebuilder.mainwindow.MainWindow;
import org.example.musicscorebuilder.mainwindow.bottom.BottomBarController;
import org.example.musicscorebuilder.mainwindow.bottom.BottomBarView;
import org.example.musicscorebuilder.mainwindow.center.CenterAreaController;
import org.example.musicscorebuilder.mainwindow.center.CenterAreaView;
import org.example.musicscorebuilder.mainwindow.left.LeftSidebarController;
import org.example.musicscorebuilder.mainwindow.left.LeftSidebarView;
import org.example.musicscorebuilder.mainwindow.left.palette.PaletteController;
import org.example.musicscorebuilder.mainwindow.left.palette.PaletteView;
import org.example.musicscorebuilder.mainwindow.left.palette.barlines.BarLinesController;
import org.example.musicscorebuilder.mainwindow.left.palette.barlines.BarLinesView;
import org.example.musicscorebuilder.mainwindow.left.palette.beamproperties.BeamPropertiesController;
import org.example.musicscorebuilder.mainwindow.left.palette.beamproperties.BeamPropertiesView;
import org.example.musicscorebuilder.mainwindow.left.palette.keysignatures.KeySignaturesController;
import org.example.musicscorebuilder.mainwindow.left.palette.keysignatures.KeySignaturesView;
import org.example.musicscorebuilder.mainwindow.left.palette.layout.LayoutController;
import org.example.musicscorebuilder.mainwindow.left.palette.layout.LayoutView;
import org.example.musicscorebuilder.mainwindow.left.palette.repeats.RepeatsController;
import org.example.musicscorebuilder.mainwindow.left.palette.repeats.RepeatsView;
import org.example.musicscorebuilder.mainwindow.left.palette.tempo.TempoController;
import org.example.musicscorebuilder.mainwindow.left.palette.tempo.TempoView;
import org.example.musicscorebuilder.mainwindow.left.palette.timesignatures.TimeSignaturesController;
import org.example.musicscorebuilder.mainwindow.left.palette.timesignatures.TimeSignaturesView;
import org.example.musicscorebuilder.mainwindow.left.properties.PropertiesView;
import org.example.musicscorebuilder.mainwindow.right.RightSidebarController;
import org.example.musicscorebuilder.mainwindow.right.RightSidebarView;
import org.example.musicscorebuilder.mainwindow.right.fileexplorer.FileExplorerController;
import org.example.musicscorebuilder.mainwindow.right.fileexplorer.FileExplorerView;
import org.example.musicscorebuilder.mainwindow.right.songinspector.SongInspectorController;
import org.example.musicscorebuilder.mainwindow.right.songinspector.SongInspectorView;
import org.example.musicscorebuilder.mainwindow.right.songinspector.lyricsphrases.SongLyricsController;
import org.example.musicscorebuilder.mainwindow.right.songinspector.lyricsphrases.SongLyricsView;
import org.example.musicscorebuilder.mainwindow.right.songinspector.songinfo.SongInfoController;
import org.example.musicscorebuilder.mainwindow.right.songinspector.songinfo.SongInfoView;
import org.example.musicscorebuilder.mainwindow.right.songinspector.songmode.SongModeController;
import org.example.musicscorebuilder.mainwindow.right.songinspector.songmode.SongModeView;
import org.example.musicscorebuilder.mainwindow.right.songinspector.songtransposition.SongTranspositionController;
import org.example.musicscorebuilder.mainwindow.right.songinspector.songtransposition.SongTranspositionView;
import org.example.musicscorebuilder.mainwindow.top.TopBarController;
import org.example.musicscorebuilder.mainwindow.top.TopBarView;
import org.example.musicscorebuilder.mainwindow.top.menu.MenuBarController;
import org.example.musicscorebuilder.mainwindow.top.menu.MenuBarView;
import org.example.musicscorebuilder.mainwindow.top.toolbar.ToolbarController;
import org.example.musicscorebuilder.mainwindow.top.toolbar.ToolbarView;
import org.example.musicscorebuilder.music.MusicScoreMode;
import org.example.musicscorebuilder.music.Page;
import org.example.musicscorebuilder.music.Score;
import org.example.musicscorebuilder.music.ScoreModeType;

import java.util.UUID;

public class AppFactory {

    private AppFactory() {}

    public static AppComponents createAppComponents() {
        EditorContext context = createInitialContext();

        var top = createTopBar(context);
        var left = createLeftSidebar(context);
        var center = createCenterArea(context);
        var right = createRightSidebar(context);
        var bottom = createBottomBar(context);

        return new AppComponents(
                new MainController(context, top.controller(), left.controller(), center.controller(), right.controller(), bottom.controller()),
                new MainWindow(top.view(), left.view(), center.view(), right.view(), bottom.view())
        );
    }

    private static Part<TopBarView, TopBarController> createTopBar(EditorContext context) {
        MenuBarView menuBarView = new MenuBarView();
        ToolbarView toolbarView = new ToolbarView();
        TopBarView topView = new TopBarView(menuBarView, toolbarView);

        MenuBarController menuBarController = new MenuBarController(menuBarView, context);
        ToolbarController toolbarController = new ToolbarController(toolbarView, context);
        TopBarController topController = new TopBarController(topView, menuBarController, toolbarController);

        return new Part<>(topView, topController);
    }

    private static Part<LeftSidebarView, LeftSidebarController> createLeftSidebar(EditorContext context) {
        var palette = createPalette(context);
        PropertiesView propertiesView = new PropertiesView();

        LeftSidebarView leftView = new LeftSidebarView(palette.view(), propertiesView);
        LeftSidebarController leftController = new LeftSidebarController(leftView, palette.controller());

        return new Part<>(leftView, leftController);
    }

    private static Part<PaletteView, PaletteController> createPalette(EditorContext context) {
        BarLinesView barLinesView = new BarLinesView();
        KeySignaturesView keySignaturesView = new KeySignaturesView();
        TimeSignaturesView timeSignaturesView = new TimeSignaturesView();
        BeamPropertiesView beamPropertiesView = new BeamPropertiesView();
        RepeatsView repeatsView = new RepeatsView();
        TempoView tempoView = new TempoView();
        LayoutView layoutView = new LayoutView();

        PaletteView paletteView = new PaletteView(
                barLinesView, keySignaturesView, timeSignaturesView, beamPropertiesView,
                repeatsView, tempoView, layoutView
        );
        PaletteController paletteController = new PaletteController(paletteView, context,
                new BarLinesController(barLinesView, context),
                new KeySignaturesController(keySignaturesView, context),
                new TimeSignaturesController(timeSignaturesView, context),
                new BeamPropertiesController(beamPropertiesView, context),
                new RepeatsController(repeatsView, context),
                new TempoController(tempoView, context),
                new LayoutController(layoutView, context)
        );

        return new Part<>(paletteView, paletteController);
    }

    private static Part<CenterAreaView, CenterAreaController> createCenterArea(EditorContext context) {
        CenterAreaView view = new CenterAreaView();
        return new Part<>(view, new CenterAreaController(view, context));
    }

    private static Part<RightSidebarView, RightSidebarController> createRightSidebar(EditorContext context) {
        SongInfoView songInfoView = new SongInfoView();
        SongTranspositionView songTranspositionView = new SongTranspositionView();
        SongModeView songModeView = new SongModeView();
        SongLyricsView songLyricsView = new SongLyricsView();
        SongInspectorView songInspectorView = new SongInspectorView(songInfoView, songTranspositionView, songModeView, songLyricsView);
        FileExplorerView fileExplorerView = new FileExplorerView();
        RightSidebarView view = new RightSidebarView(songInspectorView, fileExplorerView);

        RightSidebarController rightSidebarController = new RightSidebarController(view, context,
                new SongInspectorController(songInspectorView, context,
                        new SongInfoController(songInfoView, context),
                        new SongTranspositionController(songTranspositionView, context),
                        new SongModeController(songModeView, context),
                        new SongLyricsController(songLyricsView, context)
                ),
                new FileExplorerController(fileExplorerView, context)
        );
        return new Part<>(view, rightSidebarController);
    }

    private static Part<BottomBarView, BottomBarController> createBottomBar(EditorContext context) {
        BottomBarView view = new BottomBarView();
        return new Part<>(view, new BottomBarController(view, context));
    }

    private record Part<V, C>(V view, C controller) {}



    private static EditorContext createInitialContext() {
        EditorContext context = new EditorContext();
        Score score = createScore();
        context.setScore(score);
        context.setActiveMode(score.getModes().get(0));
        context.setDirty(false);
        return context;
    }




    public static Score createScore() {
        Score score = new Score(UUID.randomUUID().toString());
        score.setTitle("Piosenka jakaś");
        score.setSubtitle("super piosenka");
        score.setComposer("Jan Sebastian Bach");
        score.setNumberNew("123");
        score.setNumberOld("456");

        Page defaultPage = Page.defaultA4();
        MusicScoreMode musicMode = new MusicScoreMode(score, ScoreModeType.MELODY, defaultPage, 0, 0);
        score.addMode(musicMode);

        return score;
    }
}