package org.example.musicscorebuilder.mainwindow.right.songinspector.songtransposition;

import org.example.musicscorebuilder.EditorContext;

public class SongTranspositionController {
    private final SongTranspositionView view;
    private final EditorContext context;

    public SongTranspositionController(SongTranspositionView view, EditorContext context) {
        this.view = view;
        this.context = context;
        view.setOnAction(this::handleAction);
        refreshFromContext();
    }

    public void refreshFromContext() {
//        var score = context.getScore(); // dopasuj do faktycznej nazwy w EditorContext
//        if (score == null) {
//            view.setScoreAvailable(false);
//            return;
//        }
//        view.setScoreAvailable(true);
//        view.setValues(
//                score.getDefaultKeyLabel(), // dopasuj do modelu
//                score.isMaxTransposeUpEnabled(),
//                score.getMaxTransposeUpSemitones(),
//                score.isMaxTransposeDownEnabled(),
//                score.getMaxTransposeDownSemitones()
//        );
    }

    private void handleAction(SongTranspositionAction action) {
//        if (context.getScore() == null) {
//            return;
//        }
        switch (action) {
            case PREV_DEFAULT_KEY -> prevDefaultKey();
            case NEXT_DEFAULT_KEY -> nextDefaultKey();
            case MAX_UP_TOGGLED -> toggleMaxUp();
            case MAX_UP_DECREMENT -> stepMaxUp(-1);
            case MAX_UP_INCREMENT -> stepMaxUp(1);
            case MAX_DOWN_TOGGLED -> toggleMaxDown();
            case MAX_DOWN_DECREMENT -> stepMaxDown(-1);
            case MAX_DOWN_INCREMENT -> stepMaxDown(1);
        }
    }

    private void prevDefaultKey() {
        System.out.println("Obniżam tonację utworu...");
    }

    private void nextDefaultKey() {
        System.out.println("Podnoszę tonację utworu...");
    }

    private void toggleMaxUp() {
        System.out.println("Tick - max w górę");
    }

    private void stepMaxUp(int delta) {
        System.out.println("Max w górę ustawiam na: " + delta);
    }

    private void toggleMaxDown() {
        System.out.println("Tick - max w dół");
    }

    private void stepMaxDown(int delta) {
        System.out.println("Max w dół ustawiam na: " + delta);
    }
}