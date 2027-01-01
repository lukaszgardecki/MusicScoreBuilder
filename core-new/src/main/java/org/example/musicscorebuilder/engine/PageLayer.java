package org.example.musicscorebuilder.engine;

public final class PageLayer {
    public static final int X = 0;
    public static final int Y = 1;
    public static final int W = 2;
    public static final int H = 3;
    public static final int MARGIN_TOP = 4;
    public static final int MARGIN_BOTTOM = 5;
    public static final int MARGIN_LEFT = 6;
    public static final int MARGIN_RIGHT = 7;
    public static final int EFFECTIVE_W = 8;
    public static final int EFFECTIVE_H = 9;
    public static final int OCCUPIED_H = 10;
    public static final int STRIDE = 11;

    public int count;
    public double[] data;

    public void clear() {
        count = 0;
    }
}
