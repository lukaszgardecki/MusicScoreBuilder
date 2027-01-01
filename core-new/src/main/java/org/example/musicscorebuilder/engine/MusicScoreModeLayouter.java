package org.example.musicscorebuilder.engine;

import org.example.musicscorebuilder.layout.ScoreModeLayout;
import org.example.musicscorebuilder.music.MusicScoreMode;

final class MusicScoreModeLayouter {

    private MusicScoreModeLayouter() {}

    static ScoreModeLayout compute(MusicScoreMode musicSheet, ScoreModeLayout validCache) {
        ScoreModeLayout target = validCache != null
                ? validCache
                : new ScoreModeLayout(musicSheet.getScore().getId(), musicSheet.getType());

        int pageCount = 5;
        PageGeometryCalculator.computePages(musicSheet.getPage(), pageCount, target.pages);

        return target;
    }
}
