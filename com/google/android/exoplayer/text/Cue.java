package com.google.android.exoplayer.text;

import android.text.Layout.Alignment;

public class Cue {
    public static final int ANCHOR_TYPE_END;
    public static final int ANCHOR_TYPE_MIDDLE;
    public static final int ANCHOR_TYPE_START;
    public static final float DIMEN_UNSET;
    public static final int LINE_TYPE_FRACTION;
    public static final int LINE_TYPE_NUMBER;
    public static final int TYPE_UNSET;
    public final float line;
    public final int lineAnchor;
    public final int lineType;
    public final float position;
    public final int positionAnchor;
    public final float size;
    public final CharSequence text;
    public final Layout.Alignment textAlignment;

    public Cue() {
        this(null);
    }

    public Cue(CharSequence charSequence0) {
    }

    public Cue(CharSequence charSequence0, Layout.Alignment layout$Alignment0, float f, int v, int v1, float f1, int v2, float f2) {
    }
}

