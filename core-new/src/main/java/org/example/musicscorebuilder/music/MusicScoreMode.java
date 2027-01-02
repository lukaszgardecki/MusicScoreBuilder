package org.example.musicscorebuilder.music;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class MusicScoreMode extends ScoreMode {
    private final Integer maxTransposeUp;
    private final Integer maxTransposeDown;

    @JsonCreator
    public MusicScoreMode(
            @JsonProperty("type") ScoreModeType mode,
            @JsonProperty("page") Page page,
            @JsonProperty("maxTransposeUp") Integer maxTransposeUp,
            @JsonProperty("maxTransposeDown") Integer maxTransposeDown
    ) {
        super(mode, page);
        if (mode == ScoreModeType.TEXT) {
            throw new IllegalArgumentException("MusicScoreMode nie może mieć typu TEXT");
        }
        this.maxTransposeUp = maxTransposeUp;
        this.maxTransposeDown = maxTransposeDown;
    }

    public MusicScoreMode(Score score, ScoreModeType mode, Page page, Integer maxTransposeUp, Integer maxTransposeDown) {
        super(score, mode, page);
        if (mode == ScoreModeType.TEXT) {
            throw new IllegalArgumentException("MusicScoreMode nie może mieć typu TEXT");
        }
        this.maxTransposeUp = maxTransposeUp;
        this.maxTransposeDown = maxTransposeDown;
    }

    public Integer getMaxTransposeUp() { return maxTransposeUp; }
    public Integer getMaxTransposeDown() { return maxTransposeDown; }
}