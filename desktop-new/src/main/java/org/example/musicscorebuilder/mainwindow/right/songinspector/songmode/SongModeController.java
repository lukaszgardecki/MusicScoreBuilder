package org.example.musicscorebuilder.mainwindow.right.songinspector.songmode;

import org.example.musicscorebuilder.EditorContext;
import org.example.musicscorebuilder.music.ScoreModeType;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SongModeController {
    private final SongModeView view;
    private final EditorContext context;

    private final List<ScoreModeType> currentModes = new ArrayList<>();
    private ScoreModeType activeMode;

    public SongModeController(SongModeView view, EditorContext context) {
        this.view = view;
        this.context = context;
        view.setOnAction(this::handleAction);
        refreshFromContext();
    }

    public void refreshFromContext() {
        boolean hasScore = true; // tymczasowo, dopóki EditorContext nie ma Score
        if (!hasScore) {
            currentModes.clear();
            activeMode = null;
            view.setScoreAvailable(false);
            return;
        }

        view.setScoreAvailable(true);
        if (currentModes.isEmpty()) {
            currentModes.add(ScoreModeType.MELODY);
            activeMode = ScoreModeType.MELODY;
        }
        view.setModes(currentModes, activeMode);
        syncButtonStates();
    }

    private void handleAction(SongModeAction action) {
        // if (context.getScore() == null) {
        //     return;
        // }
        switch (action) {
            case ADD_MODE_REQUESTED -> handleAddMode();
            case REMOVE_SELECTED_MODE_REQUESTED -> handleRemoveSelectedMode();
            case MODE_SELECTED -> handleModeSelected();
        }
    }

    private void handleAddMode() {
        List<ScoreModeType> candidates = Arrays.stream(ScoreModeType.values())
                .filter(type -> !currentModes.contains(type))
                .toList();
        if (candidates.isEmpty()) {
            return;
        }

        view.showAddModeDialog(candidates).ifPresent(selectedType -> {
            currentModes.add(selectedType);
            activeMode = selectedType;
            view.setModes(currentModes, activeMode);
            syncButtonStates();
        });
    }

    private void handleRemoveSelectedMode() {
        ScoreModeType selected = view.getSelectedMode();
        if (selected == null || currentModes.size() <= 1) {
            syncButtonStates();
            return;
        }
        if (!view.showConfirmRemoveDialog(selected)) {
            return;
        }

        currentModes.remove(selected);
        activeMode = currentModes.get(0);
        view.setModes(currentModes, activeMode);
        syncButtonStates();
    }

    private void handleModeSelected() {
        activeMode = view.getSelectedMode();
        syncButtonStates();
    }

    private void syncButtonStates() {
        // boolean hasScore = context.getScore() != null;
        boolean hasScore = true;
        boolean hasAvailableTypesToAdd = Arrays.stream(ScoreModeType.values())
                .anyMatch(type -> !currentModes.contains(type));
        boolean canRemove = hasScore && activeMode != null && currentModes.size() > 1;

        view.setAddEnabled(hasScore && hasAvailableTypesToAdd);
        view.setRemoveEnabled(canRemove);
    }
}