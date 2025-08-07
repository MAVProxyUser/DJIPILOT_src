package com.google.android.exoplayer.text.ttml;

import java.util.Map;
import java.util.regex.Pattern;

final class TtmlColorParser {
    static final int AQUA;
    static final int BLACK;
    static final int BLUE;
    private static final Map COLOR_NAME_MAP;
    static final int CYAN;
    static final int FUCHSIA;
    static final int GRAY;
    static final int GREEN;
    static final int LIME;
    static final int MAGENTA;
    static final int MAROON;
    static final int NAVY;
    static final int OLIVE;
    static final int PURPLE;
    static final int RED;
    private static final String RGB;
    private static final String RGBA;
    private static final Pattern RGBA_PATTERN;
    private static final Pattern RGB_PATTERN;
    static final int SILVER;
    static final int TEAL;
    static final int TRANSPARENT;
    static final int WHITE;
    static final int YELLOW;

    static {
    }

    private static int argb(int v, int v1, int v2, int v3) {
        return v << 24 | v1 << 16 | v2 << 8 | v3;
    }

    public static int parseColor(String s) {
    }

    private static int rgb(int v, int v1, int v2) {
    }
}

