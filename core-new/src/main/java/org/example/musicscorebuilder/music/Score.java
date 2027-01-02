package org.example.musicscorebuilder.music;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Score {
    private final String id;
    private String numberNew, numberOld, title, subtitle, composer;

    @JsonProperty("modes")
    private final List<ScoreMode> modes = new ArrayList<>();

    @JsonCreator
    public Score(@JsonProperty("id") String id) {
        this.id = Objects.requireNonNull(id, "id");
    }

    public String getId() { return id; }

    public List<ScoreMode> getModes() { return Collections.unmodifiableList(modes); }

    @JsonProperty("modes")
    public void setModes(List<ScoreMode> modes) {
        this.modes.clear();
        if (modes != null) {
            for (ScoreMode mode : modes) {
                if (mode != null) {
                    mode.setScore(this);
                    this.modes.add(mode);
                }
            }
        }
    }

    public void addMode(ScoreMode mode) {
        Objects.requireNonNull(mode, "mode");
        mode.setScore(this);
        modes.add(mode);
    }

    public String getNumberNew() { return numberNew; }
    public void setNumberNew(String numberNew) { this.numberNew = numberNew; }

    public String getNumberOld() { return numberOld; }
    public void setNumberOld(String numberOld) { this.numberOld = numberOld; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getSubtitle() { return subtitle; }
    public void setSubtitle(String subtitle) { this.subtitle = subtitle; }

    public String getComposer() { return composer; }
    public void setComposer(String composer) { this.composer = composer; }
}