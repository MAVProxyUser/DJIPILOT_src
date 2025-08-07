package com.google.android.material.resources;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextPaint;
import androidx.core.content.res.ResourcesCompat.FontCallback;

public class TextAppearance {
    private static final String TAG;
    private static final int TYPEFACE_MONOSPACE;
    private static final int TYPEFACE_SANS;
    private static final int TYPEFACE_SERIF;
    private Typeface font;
    public final String fontFamily;
    private final int fontFamilyResourceId;
    private boolean fontResolved;
    public final ColorStateList shadowColor;
    public final float shadowDx;
    public final float shadowDy;
    public final float shadowRadius;
    public final boolean textAllCaps;
    public final ColorStateList textColor;
    public final ColorStateList textColorHint;
    public final ColorStateList textColorLink;
    public final float textSize;
    public final int textStyle;
    public final int typeface;

    public TextAppearance(Context context0, int v) {
    }

    static Typeface access$002(TextAppearance textAppearance0, Typeface typeface0) {
    }

    static boolean access$102(TextAppearance textAppearance0, boolean z) {
        textAppearance0.fontResolved = z;
        return z;
    }

    static void access$200(TextAppearance textAppearance0) {
    }

    private void createFallbackTypeface() {
        if(this.font == null) {
            this.font = Typeface.create(this.fontFamily, this.textStyle);
        }
        if(this.font == null) {
            switch(this.typeface) {
                case 1: {
                    this.font = Typeface.SANS_SERIF;
                    break;
                }
                case 2: {
                    this.font = Typeface.SERIF;
                    break;
                }
                case 3: {
                    this.font = Typeface.MONOSPACE;
                    break;
                }
                default: {
                    this.font = Typeface.DEFAULT;
                }
            }
            Typeface typeface0 = this.font;
            if(typeface0 != null) {
                this.font = Typeface.create(typeface0, this.textStyle);
            }
        }
    }

    public Typeface getFont(Context context0) {
    }

    public void getFontAsync(Context context0, TextPaint textPaint0, FontCallback resourcesCompat$FontCallback0) {

        class com.google.android.material.resources.TextAppearance.1 extends FontCallback {
            final FontCallback val$callback;
            final TextPaint val$textPaint;

            com.google.android.material.resources.TextAppearance.1(TextAppearance textAppearance0, TextPaint textPaint0, FontCallback resourcesCompat$FontCallback0) {
            }

            @Override  // androidx.core.content.res.ResourcesCompat$FontCallback
            public void onFontRetrievalFailed(int v) {
            }

            @Override  // androidx.core.content.res.ResourcesCompat$FontCallback
            public void onFontRetrieved(Typeface typeface0) {
            }
        }

    }

    public void updateDrawState(Context context0, TextPaint textPaint0, FontCallback resourcesCompat$FontCallback0) {
    }

    public void updateMeasureState(Context context0, TextPaint textPaint0, FontCallback resourcesCompat$FontCallback0) {
    }

    public void updateTextPaintMeasureState(TextPaint textPaint0, Typeface typeface0) {
        textPaint0.setTypeface(typeface0);
        int v = ~typeface0.getStyle() & this.textStyle;
        textPaint0.setFakeBoldText((v & 1) != 0);
        textPaint0.setTextSkewX(((v & 2) == 0 ? 0.0f : -0.25f));
        textPaint0.setTextSize(this.textSize);
    }
}

