package org.example.musicscorebuilder.mainwindow.right.songinspector.songinfo;

import org.example.musicscorebuilder.EditorContext;

public class SongInfoController {
    private final SongInfoView view;
    private final EditorContext context;

    public SongInfoController(SongInfoView view, EditorContext context) {
        this.view = view;
        this.context = context;
        view.setOnAction(this::handleAction);
        refreshFromContext();
    }

    public void refreshFromContext() {
//        var score = context.getScore();
//        if (score == null) {
//            view.setValues("", "", "", "", "");
//            return;
//        }
//        view.setValues(
//                score.getTitle(),
//                score.getSubtitle(),
//                score.getNewNumber(),
//                score.getOldNumber(),
//                score.getComposer()
//        );
    }

    private void handleAction(SongInfoAction action, String value) {
        switch (action) {
            case TITLE_CHANGED -> updateTitle(value);
            case SUBTITLE_CHANGED -> updateSubtitle(value);
            case NEW_NUMBER_CHANGED -> updateNewNumber(value);
            case OLD_NUMBER_CHANGED -> updateOldNumber(value);
            case COMPOSER_CHANGED -> updateComposer(value);
        }
    }

    private void updateTitle(String value) {
        System.out.println("Aktualizacja tytułu: " + value);
    }

    private void updateSubtitle(String value) {
        System.out.println("Aktualizacja podtytułu: " + value);
    }

    private void updateNewNumber(String value) {
        System.out.println("Aktualizacja nowego numeru: " + value);
    }

    private void updateOldNumber(String value) {
        System.out.println("Aktualizacja starego numeru: " + value);
    }

    private void updateComposer(String value) {
        System.out.println("Aktualizacja kompozytora: " + value);
    }
}