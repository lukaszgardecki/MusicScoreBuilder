package org.example.musicscorebuilder.music;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class TextMode extends ScoreMode {
    @JsonCreator
    public TextMode(@JsonProperty("page") Page page) {
        super(ScoreModeType.TEXT, page);
    }

    public TextMode(Score score, Page page) {
        super(score, ScoreModeType.TEXT, page);
    }
}