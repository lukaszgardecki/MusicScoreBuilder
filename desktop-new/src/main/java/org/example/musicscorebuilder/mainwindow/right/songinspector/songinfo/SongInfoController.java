package org.example.musicscorebuilder.mainwindow.right.songinspector.songinfo;

import org.example.musicscorebuilder.EditorContext;
import org.example.musicscorebuilder.history.UndoableCommand;
import org.example.musicscorebuilder.music.Score;

import java.util.Objects;
import java.util.function.Consumer;

public class SongInfoController {
    private final SongInfoView view;
    private final EditorContext context;

    public SongInfoController(SongInfoView view, EditorContext context) {
        this.view = view;
        this.context = context;
        view.setOnAction(this::handleAction);
        context.scoreProperty().addListener((obs, oldScore, newScore) -> refreshFromContext());
        refreshFromContext();
    }

    public void refreshFromContext() {
        Score score = context.getScore();
        if (score == null) {
            view.setValues("", "", "", "", "");
            return;
        }
        view.setValues(
                safe(score.getTitle()),
                safe(score.getSubtitle()),
                safe(score.getNumberNew()),
                safe(score.getNumberOld()),
                safe(score.getComposer())
        );
    }

    private void handleAction(SongInfoAction action, String value) {
        Score score = context.getScore();
        if (score == null) return;

        String normalized = safe(value);

        switch (action) {
            case TITLE_CHANGED -> applyIfChanged(score.getTitle(), normalized, score::setTitle);
            case SUBTITLE_CHANGED -> applyIfChanged(score.getSubtitle(), normalized, score::setSubtitle);
            case NEW_NUMBER_CHANGED -> applyIfChanged(score.getNumberNew(), normalized, score::setNumberNew);
            case OLD_NUMBER_CHANGED -> applyIfChanged(score.getNumberOld(), normalized, score::setNumberOld);
            case COMPOSER_CHANGED -> applyIfChanged(score.getComposer(), normalized, score::setComposer);
        }
    }

    private void applyIfChanged(String currentValue, String newValue, Consumer<String> setter) {
        String oldValue = safe(currentValue);
        if (Objects.equals(oldValue, newValue)) {
            return;
        }

        context.executeCommand(new UndoableCommand() {
            @Override
            public void execute() {
                setter.accept(newValue);
                refreshFromContext();
            }

            @Override
            public void undo() {
                setter.accept(oldValue);
                refreshFromContext();
            }
        });
    }

    private static String safe(String value) {
        return value == null ? "" : value;
    }
}