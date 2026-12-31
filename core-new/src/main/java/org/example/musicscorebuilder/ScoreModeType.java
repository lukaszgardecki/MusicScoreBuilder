package org.example.musicscorebuilder;

public enum ScoreModeType {
    MELODY("Melodia"),
    HARMONY("Harmonizacja"),
    TEXT("Tekst");

    private final String label;

    ScoreModeType(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return label;
    }
}