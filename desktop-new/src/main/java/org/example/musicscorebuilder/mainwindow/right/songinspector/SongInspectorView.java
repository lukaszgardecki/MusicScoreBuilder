package org.example.musicscorebuilder.mainwindow.right.songinspector;

import javafx.geometry.Insets;
import javafx.scene.layout.VBox;
import org.example.musicscorebuilder.components.OverlayScrollPane;
import org.example.musicscorebuilder.mainwindow.right.songinspector.lyricsphrases.SongLyricsView;
import org.example.musicscorebuilder.mainwindow.right.songinspector.songinfo.SongInfoView;
import org.example.musicscorebuilder.mainwindow.right.songinspector.songmode.SongModeView;
import org.example.musicscorebuilder.mainwindow.right.songinspector.songtransposition.SongTranspositionView;

public class SongInspectorView extends OverlayScrollPane {
    private final SongInfoView songInfoView;
    private final SongTranspositionView songTranspositionView;
    private final SongModeView viewModeView;
    private final SongLyricsView songLyricsView;

    public SongInspectorView(
            SongInfoView songInfoView,
            SongTranspositionView transpositionView,
            SongModeView songModeView,
            SongLyricsView songLyricsView
    ) {
        super(createContent(
                songInfoView,
                transpositionView,
                songModeView,
                songLyricsView
        ));
        this.songInfoView = songInfoView;
        this.songTranspositionView = transpositionView;
        this.viewModeView = songModeView;
        this.songLyricsView = songLyricsView;

        getStyleClass().add("song-inspector-scroll");
    }

    private static VBox createContent(
            SongInfoView songInfoView,
            SongTranspositionView songTranspositionView,
            SongModeView songModeView,
            SongLyricsView songLyricsView
    ) {
        VBox content = new VBox(10);
        content.setPadding(new Insets(10));
        content.getStyleClass().add("right-section");
        content.getChildren().addAll(
                songInfoView,
                songTranspositionView,
                songModeView,
                songLyricsView
        );
        return content;
    }

    public void setScoreAvailable(boolean available) {
        songInfoView.setScoreAvailable(available);
        songTranspositionView.setScoreAvailable(available);
//        viewModeView.setScoreAvailable(available);
//        songLyricsView.setScoreAvailable(available);
    }
}