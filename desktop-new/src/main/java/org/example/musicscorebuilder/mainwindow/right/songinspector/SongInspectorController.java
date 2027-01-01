package org.example.musicscorebuilder.mainwindow.right.songinspector;

import org.example.musicscorebuilder.EditorContext;
import org.example.musicscorebuilder.mainwindow.right.songinspector.lyricsphrases.SongLyricsController;
import org.example.musicscorebuilder.mainwindow.right.songinspector.songinfo.SongInfoController;
import org.example.musicscorebuilder.mainwindow.right.songinspector.songmode.SongModeController;
import org.example.musicscorebuilder.mainwindow.right.songinspector.songtransposition.SongTranspositionController;

public class SongInspectorController {
    private final SongInspectorView view;
    private final EditorContext editorContext;
    private final SongInfoController songInfoController;
    private final SongTranspositionController songTranspositionController;
    private final SongModeController songModeController;
    private final SongLyricsController songLyricsController;

    public SongInspectorController(SongInspectorView view, EditorContext editorContext,
                                   SongInfoController songInfoController,
                                   SongTranspositionController songTranspositionController,
                                   SongModeController songModeController,
                                   SongLyricsController songLyricsController
    ) {
        this.view = view;
        this.editorContext = editorContext;
        this.songInfoController = songInfoController;
        this.songTranspositionController = songTranspositionController;
        this.songModeController = songModeController;
        this.songLyricsController = songLyricsController;

        editorContext.scoreProperty().addListener((obs, oldScore, newScore) -> refreshFromContext());
        refreshFromContext();
    }

    public void refreshFromContext() {
        boolean available = editorContext.getScore() != null;
        view.setScoreAvailable(available);

        songInfoController.refreshFromContext();
        songTranspositionController.refreshFromContext();
        songModeController.refreshFromContext();
//        songLyricsController.refreshFromContext();
    }
}