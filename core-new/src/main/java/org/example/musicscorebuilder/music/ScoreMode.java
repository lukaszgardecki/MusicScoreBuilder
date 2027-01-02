package org.example.musicscorebuilder.music;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import java.util.Objects;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = MusicScoreMode.class, name = "MELODY"),
        @JsonSubTypes.Type(value = MusicScoreMode.class, name = "HARMONY"),
        @JsonSubTypes.Type(value = TextMode.class, name = "TEXT")
})
public abstract class ScoreMode {
    @JsonIgnore
    private Score score;
    private final ScoreModeType type;
    private Page page;

    protected ScoreMode(ScoreModeType type, Page page) {
        this.type = Objects.requireNonNull(type, "mode");
        this.page = Objects.requireNonNull(page, "page");
    }

    protected ScoreMode(Score score, ScoreModeType type, Page page) {
        this.score = Objects.requireNonNull(score, "score");
        this.type = Objects.requireNonNull(type, "mode");
        this.page = Objects.requireNonNull(page, "page");
    }

    @JsonIgnore
    public Score getScore() { return score; }
    public void setScore(Score score) { this.score = score; }

    public ScoreModeType getType() { return type; }

    public Page getPage() { return page; }
    public void setPage(Page page) { this.page = Objects.requireNonNull(page, "page"); }
}