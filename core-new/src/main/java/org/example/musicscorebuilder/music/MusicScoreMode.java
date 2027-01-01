package org.example.musicscorebuilder.music;

public class MusicScoreMode extends ScoreMode {
    private final Integer maxTransposeUp;
    private final Integer maxTransposeDown;

    public MusicScoreMode(Score score, ScoreModeType mode, Page page, Integer maxTransposeUp, Integer maxTransposeDown) {
        super(score, mode, page);
        if (mode == ScoreModeType.TEXT) throw new IllegalArgumentException("MusicScoreMode nie może mieć typu TEXT");
        this.maxTransposeUp = maxTransposeUp;
        this.maxTransposeDown = maxTransposeDown;
    }

    public Integer getMaxTransposeUp() { return maxTransposeUp; }
    public Integer getMaxTransposeDown() { return maxTransposeDown; }
}
