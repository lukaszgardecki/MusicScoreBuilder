package org.example.musicscorebuilder.mainwindow.left.palette.barlines;

import org.example.musicscorebuilder.EditorContext;

public class BarLinesController {
    private final BarLinesView view;
    private final EditorContext context;

    public BarLinesController(BarLinesView view, EditorContext context) {
        this.view = view;
        this.context = context;
        view.setOnAction(this::handleAction);
    }

    private void handleAction(BarLineAction action) {
        switch (action) {
            case SINGLE         -> setBarLine("SINGLE");
            case DOUBLE_LIGHT   -> setBarLine("DOUBLE_LIGHT");
            case DOUBLE_HEAVY   -> setBarLine("DOUBLE_HEAVY");
            case HEAVY          -> setBarLine("HEAVY");
            case FINAL          -> setBarLine("FINAL");
            case FINAL_REVERSED -> setBarLine("FINAL_REVERSED");
            case REPEAT_LEFT    -> setBarLine("REPEAT_LEFT");
            case REPEAT_RIGHT   -> setBarLine("REPEAT_RIGHT");
            case REPEAT_BOTH    -> setBarLine("REPEAT_BOTH");
            case SHORTER        -> setBarLine("SHORTER");
            case SHORT          -> setBarLine("SHORT");
            case TICK_SHORT     -> setBarLine("TICK_SHORT");
            case TICK_LONG      -> setBarLine("TICK_LONG");
            case DOTTED         -> setBarLine("DOTTED");
            case DASHED         -> setBarLine("DASHED");
            case NONE           -> setBarLine("NONE");
        }
    }

    private void setBarLine(String type) {
        System.out.println("Kreska taktowa: " + type + "...");
    }
}
