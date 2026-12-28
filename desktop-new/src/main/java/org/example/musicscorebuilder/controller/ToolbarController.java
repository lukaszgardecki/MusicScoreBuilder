package org.example.musicscorebuilder.controller;

import org.example.musicscorebuilder.EditorContext;
import org.example.musicscorebuilder.ui.ToolbarAction;
import org.example.musicscorebuilder.ui.ToolbarView;

public class ToolbarController {
    private final ToolbarView view;
    private final EditorContext context;

    public ToolbarController(ToolbarView view, EditorContext context) {
        this.view = view;
        this.context = context;
        view.setOnAction(this::handleAction);
    }

    private void handleAction(ToolbarAction action) {
        switch (action) {
            case TOGGLE_MODE    -> toggleMode();

            case DURATION_32    -> setDuration(32);
            case DURATION_16    -> setDuration(16);
            case DURATION_8     -> setDuration(8);
            case DURATION_4     -> setDuration(4);
            case DURATION_2     -> setDuration(2);
            case DURATION_1     -> setDuration(1);

            case TOGGLE_DOT     -> toggleDot();
            case CREATE_REST    -> createRest();

            case DOUBLE_FLAT    -> toggleDoubleFlat();
            case FLAT           -> toggleFlat();
            case NATURAL        -> toggleNatural();
            case SHARP          -> toggleSharp();
            case DOUBLE_SHARP   -> toggleDoubleSharp();

            case ADD_TIE        -> addTie();
            case ADD_SLUR       -> addSlur();

            case VOICE_1        -> activateVoice(1);
            case VOICE_2        -> activateVoice(2);
            case VOICE_3        -> activateVoice(3);
            case VOICE_4        -> activateVoice(4);

            case ADD_MEASURE    -> addMeasure();
            case REMOVE_MEASURE -> removeMeasure();
        }
    }

    private void toggleMode() {
        System.out.println("Zmieniam tryb...");
    }

    private void setDuration(int duration) {
        System.out.println("Ustawiam długość " + duration + "...");
    }

    private void toggleDot() {
        System.out.println("Kropka...");
    }

    private void createRest() {
        System.out.println("Pauza...");
    }

    private void toggleDoubleFlat() {
        System.out.println("Podwójny bemol...");
    }

    private void toggleFlat() {
        System.out.println("Bemol...");
    }

    private void toggleNatural() {
        System.out.println("Kasownik");
    }

    private void toggleSharp() {
        System.out.println("Krzyżyk...");
    }

    private void toggleDoubleSharp() {
        System.out.println("Podwójny krzyżyk...");
    }

    private void addTie() {
        System.out.println("Łuk łączący nuty...");
    }

    private void addSlur() {
        System.out.println("Łuk legato...");
    }

    private void activateVoice(int number) {
        System.out.println("Głos " + number + "...");
    }

    private void addMeasure() {
        System.out.println("Dodaj takt na końcu...");
    }

    private void removeMeasure() {
        System.out.println("Usuń takt na końcu...");
    }
}