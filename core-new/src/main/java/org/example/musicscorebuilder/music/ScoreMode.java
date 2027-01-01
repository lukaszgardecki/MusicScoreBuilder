package org.example.musicscorebuilder.music;

import java.util.Objects;

public abstract class ScoreMode {
    private final Score score;
    private final ScoreModeType type;
    private Page page;

    protected ScoreMode(Score score, ScoreModeType type, Page page) {
        this.score = Objects.requireNonNull(score, "score");
        this.type = Objects.requireNonNull(type, "mode");
        this.page = Objects.requireNonNull(page, "page");
    }

    public Score getScore() { return score; }
    public ScoreModeType getType() { return type; }

    public Page getPage() { return page; }
    public void setPage(Page page) { this.page = Objects.requireNonNull(page, "page"); }
}
