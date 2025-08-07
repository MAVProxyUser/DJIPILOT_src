package com.google.android.exoplayer.text;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import java.util.List;

public final class SubtitleLayout extends View {
    private static final int ABSOLUTE;
    public static final float DEFAULT_BOTTOM_PADDING_FRACTION;
    public static final float DEFAULT_TEXT_SIZE_FRACTION;
    private static final int FRACTIONAL;
    private static final int FRACTIONAL_IGNORE_PADDING;
    private boolean applyEmbeddedStyles;
    private float bottomPaddingFraction;
    private List cues;
    private final List painters;
    private CaptionStyleCompat style;
    private float textSize;
    private int textSizeType;

    public SubtitleLayout(Context context0) {
    }

    public SubtitleLayout(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // android.view.View
    public void dispatchDraw(Canvas canvas0) {
    }

    public void setApplyEmbeddedStyles(boolean z) {
    }

    public void setBottomPaddingFraction(float f) {
    }

    public void setCues(List list0) {
    }

    public void setFixedTextSize(int v, float f) {
    }

    public void setFractionalTextSize(float f) {
    }

    public void setFractionalTextSize(float f, boolean z) {
        this.setTextSize(((int)z), f);
    }

    public void setStyle(CaptionStyleCompat captionStyleCompat0) {
    }

    private void setTextSize(int v, float f) {
    }
}

