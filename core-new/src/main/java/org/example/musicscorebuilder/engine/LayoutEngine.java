package org.example.musicscorebuilder.engine;

import org.example.musicscorebuilder.layout.ScoreModeLayout;
import org.example.musicscorebuilder.music.MusicScoreMode;
import org.example.musicscorebuilder.music.ScoreMode;
import org.example.musicscorebuilder.music.TextMode;

import java.util.Objects;

public class LayoutEngine {

    public ScoreModeLayout compute(ScoreMode mode) {
        return compute(mode, null);
    }

    public ScoreModeLayout compute(ScoreMode mode, ScoreModeLayout cache) {
        ScoreModeLayout validCache = isCacheValid(mode, cache) ? cache : null;

        if (mode instanceof MusicScoreMode musicSheet) {
            return MusicScoreModeLayouter.compute(musicSheet, validCache);
        } else if (mode instanceof TextMode text) {
            return TextModeLayouter.compute(text, validCache);
        }

        throw new IllegalArgumentException("Unsupported ScoreMode: " + mode);
    }

    private boolean isCacheValid(ScoreMode mode, ScoreModeLayout cache) {
        if (mode == null || cache == null) return false;
        return cache.getType() == mode.getType()
                && Objects.equals(cache.getScoreId(), mode.getScore().getId());
    }
}
