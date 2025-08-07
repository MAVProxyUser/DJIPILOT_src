package com.google.android.exoplayer.text;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout.Alignment;
import android.text.StaticLayout;
import android.text.TextPaint;

final class CuePainter {
    private static final float INNER_PADDING_RATIO;
    private static final String TAG;
    private boolean applyEmbeddedStyles;
    private int backgroundColor;
    private float bottomPaddingFraction;
    private final float cornerRadius;
    private float cueLine;
    private int cueLineAnchor;
    private int cueLineType;
    private float cuePosition;
    private int cuePositionAnchor;
    private float cueSize;
    private CharSequence cueText;
    private Layout.Alignment cueTextAlignment;
    private int edgeColor;
    private int edgeType;
    private int foregroundColor;
    private final RectF lineBounds;
    private final float outlineWidth;
    private final Paint paint;
    private int parentBottom;
    private int parentLeft;
    private int parentRight;
    private int parentTop;
    private final float shadowOffset;
    private final float shadowRadius;
    private final float spacingAdd;
    private final float spacingMult;
    private StaticLayout textLayout;
    private int textLeft;
    private int textPaddingX;
    private final TextPaint textPaint;
    private float textSizePx;
    private int textTop;
    private int windowColor;

    public CuePainter(Context context0) {
        this.lineBounds = new RectF();
        TypedArray typedArray0 = context0.obtainStyledAttributes(null, new int[]{0x1010217, 0x1010218}, 0, 0);
        this.spacingAdd = (float)typedArray0.getDimensionPixelSize(0, 0);
        this.spacingMult = typedArray0.getFloat(1, 1.0f);
        typedArray0.recycle();
        float f = (float)Math.round(((float)context0.getResources().getDisplayMetrics().densityDpi) * 2.0f / 160.0f);
        this.cornerRadius = f;
        this.outlineWidth = f;
        this.shadowRadius = f;
        this.shadowOffset = f;
        this.textPaint = new TextPaint();
        this.textPaint.setAntiAlias(true);
        this.textPaint.setSubpixelText(true);
        this.paint = new Paint();
        this.paint.setAntiAlias(true);
        this.paint.setStyle(Paint.Style.FILL);
    }

    private static boolean areCharSequencesEqual(CharSequence charSequence0, CharSequence charSequence1) {
        return charSequence0 == charSequence1 || charSequence0 != null && (charSequence0.equals(charSequence1));
    }

    public void draw(Cue cue0, boolean z, CaptionStyleCompat captionStyleCompat0, float f, float f1, Canvas canvas0, int v, int v1, int v2, int v3) {
    }

    private void drawLayout(Canvas canvas0) {
    }
}

