package org.example.musicscorebuilder.layout;

import org.example.musicscorebuilder.engine.PageLayer;
import org.example.musicscorebuilder.music.ScoreModeType;

public class ScoreModeLayout {
    private final String scoreId;
    private final ScoreModeType type;

    public final PageLayer pages = new PageLayer();

    public ScoreModeLayout(String scoreId, ScoreModeType type) {
        this.scoreId = scoreId;
        this.type = type;
    }

    public String getScoreId() { return scoreId; }
    public ScoreModeType getType() { return type; }
}
