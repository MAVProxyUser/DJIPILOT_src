package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build.VERSION;
import android.text.TextPaint;
import android.view.View;
import androidx.appcompat.R.styleable;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.text.TextDirectionHeuristicsCompat;
import androidx.core.view.ViewCompat;

public final class CollapsingTextHelper {
    private static final boolean DEBUG_DRAW;
    private static final Paint DEBUG_DRAW_PAINT;
    private static final boolean USE_SCALING_TEXTURE;
    private boolean boundsChanged;
    private final Rect collapsedBounds;
    private float collapsedDrawX;
    private float collapsedDrawY;
    private int collapsedShadowColor;
    private float collapsedShadowDx;
    private float collapsedShadowDy;
    private float collapsedShadowRadius;
    private ColorStateList collapsedTextColor;
    private int collapsedTextGravity;
    private float collapsedTextSize;
    private Typeface collapsedTypeface;
    private final RectF currentBounds;
    private float currentDrawX;
    private float currentDrawY;
    private float currentTextSize;
    private Typeface currentTypeface;
    private boolean drawTitle;
    private final Rect expandedBounds;
    private float expandedDrawX;
    private float expandedDrawY;
    private float expandedFraction;
    private int expandedShadowColor;
    private float expandedShadowDx;
    private float expandedShadowDy;
    private float expandedShadowRadius;
    private ColorStateList expandedTextColor;
    private int expandedTextGravity;
    private float expandedTextSize;
    private Bitmap expandedTitleTexture;
    private Typeface expandedTypeface;
    private boolean isRtl;
    private TimeInterpolator positionInterpolator;
    private float scale;
    private int[] state;
    private CharSequence text;
    private final TextPaint textPaint;
    private TimeInterpolator textSizeInterpolator;
    private CharSequence textToDraw;
    private float textureAscent;
    private float textureDescent;
    private Paint texturePaint;
    private final TextPaint tmpPaint;
    private boolean useTexture;
    private final View view;

    static {
    }

    public CollapsingTextHelper(View view0) {
    }

    private static int blendColors(int v, int v1, float f) {
    }

    private void calculateBaseOffsets() {
    }

    public float calculateCollapsedTextWidth() {
    }

    private void calculateCurrentOffsets() {
    }

    private boolean calculateIsRtl(CharSequence charSequence0) {
        return ViewCompat.Kkkkkkkkkkkkkkkkkkkk(this.view) == 1 ? TextDirectionHeuristicsCompat.Vk.isRtl(charSequence0, 0, charSequence0.length()) : TextDirectionHeuristicsCompat.Vj.isRtl(charSequence0, 0, charSequence0.length());
    }

    private void calculateOffsets(float f) {
    }

    private void calculateUsingTextSize(float f) {
    }

    private void clearTexture() {
    }

    public void draw(Canvas canvas0) {
        float f2;
        int v = canvas0.save();
        if(this.textToDraw != null && (this.drawTitle)) {
            float f = this.currentDrawX;
            float f1 = this.currentDrawY;
            int v1 = !this.useTexture || this.expandedTitleTexture == null ? 0 : 1;
            if(v1 == 0) {
                f2 = this.textPaint.ascent() * this.scale;
                this.textPaint.descent();
            }
            else {
                f2 = this.textureAscent * this.scale;
            }
            if(v1 != 0) {
                f1 += f2;
            }
            float f3 = this.scale;
            if(f3 != 1.0f) {
                canvas0.scale(f3, f3, f, f1);
            }
            if(v1 == 0) {
                canvas0.drawText(this.textToDraw, 0, this.textToDraw.length(), f, f1, this.textPaint);
            }
            else {
                canvas0.drawBitmap(this.expandedTitleTexture, f, f1, this.texturePaint);
            }
        }
        canvas0.restoreToCount(v);
    }

    private void ensureExpandedTexture() {
    }

    public void getCollapsedTextActualBounds(RectF rectF0) {
    }

    public ColorStateList getCollapsedTextColor() {
    }

    public int getCollapsedTextGravity() {
    }

    public float getCollapsedTextHeight() {
    }

    public float getCollapsedTextSize() {
        return this.collapsedTextSize;
    }

    public Typeface getCollapsedTypeface() {
    }

    public int getCurrentCollapsedTextColor() {
    }

    private int getCurrentExpandedTextColor() {
    }

    public ColorStateList getExpandedTextColor() {
    }

    public int getExpandedTextGravity() {
        return this.expandedTextGravity;
    }

    public float getExpandedTextSize() {
        return this.expandedTextSize;
    }

    public Typeface getExpandedTypeface() {
    }

    public float getExpansionFraction() {
        return this.expandedFraction;
    }

    public CharSequence getText() {
    }

    private void getTextPaintCollapsed(TextPaint textPaint0) {
    }

    private void interpolateBounds(float f) {
    }

    private static boolean isClose(float f, float f1) {
    }

    public final boolean isStateful() {
    }

    private static float lerp(float f, float f1, float f2, TimeInterpolator timeInterpolator0) {
    }

    void onBoundsChanged() {
    }

    private Typeface readFontFamilyTypeface(int v) {
    }

    public void recalculate() {
    }

    private static boolean rectEquals(Rect rect0, int v, int v1, int v2, int v3) {
    }

    public void setCollapsedBounds(int v, int v1, int v2, int v3) {
    }

    public void setCollapsedTextAppearance(int v) {
        TintTypedArray tintTypedArray0 = TintTypedArray.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.view.getContext(), v, styleable.TextAppearance);
        if(tintTypedArray0.hasValue(styleable.TextAppearance_android_textColor)) {
            this.collapsedTextColor = tintTypedArray0.getColorStateList(styleable.TextAppearance_android_textColor);
        }
        if(tintTypedArray0.hasValue(styleable.TextAppearance_android_textSize)) {
            this.collapsedTextSize = (float)tintTypedArray0.getDimensionPixelSize(styleable.TextAppearance_android_textSize, ((int)this.collapsedTextSize));
        }
        this.collapsedShadowColor = tintTypedArray0.getInt(styleable.TextAppearance_android_shadowColor, 0);
        this.collapsedShadowDx = tintTypedArray0.getFloat(styleable.TextAppearance_android_shadowDx, 0.0f);
        this.collapsedShadowDy = tintTypedArray0.getFloat(styleable.TextAppearance_android_shadowDy, 0.0f);
        this.collapsedShadowRadius = tintTypedArray0.getFloat(styleable.TextAppearance_android_shadowRadius, 0.0f);
        tintTypedArray0.recycle();
        if(Build.VERSION.SDK_INT >= 16) {
            this.collapsedTypeface = this.readFontFamilyTypeface(v);
        }
        this.recalculate();
    }

    public void setCollapsedTextColor(ColorStateList colorStateList0) {
    }

    public void setCollapsedTextGravity(int v) {
    }

    public void setCollapsedTextSize(float f) {
    }

    public void setCollapsedTypeface(Typeface typeface0) {
    }

    public void setExpandedBounds(int v, int v1, int v2, int v3) {
        if(!CollapsingTextHelper.rectEquals(this.expandedBounds, v, v1, v2, v3)) {
            this.expandedBounds.set(v, v1, v2, v3);
            this.boundsChanged = true;
            this.onBoundsChanged();
        }
    }

    public void setExpandedTextAppearance(int v) {
    }

    public void setExpandedTextColor(ColorStateList colorStateList0) {
    }

    public void setExpandedTextGravity(int v) {
        if(this.expandedTextGravity != v) {
            this.expandedTextGravity = v;
            this.recalculate();
        }
    }

    public void setExpandedTextSize(float f) {
    }

    public void setExpandedTypeface(Typeface typeface0) {
        if(this.expandedTypeface != typeface0) {
            this.expandedTypeface = typeface0;
            this.recalculate();
        }
    }

    public void setExpansionFraction(float f) {
    }

    private void setInterpolatedTextSize(float f) {
    }

    public void setPositionInterpolator(TimeInterpolator timeInterpolator0) {
    }

    public final boolean setState(int[] arr_v) {
    }

    public void setText(CharSequence charSequence0) {
    }

    public void setTextSizeInterpolator(TimeInterpolator timeInterpolator0) {
        this.textSizeInterpolator = timeInterpolator0;
        this.recalculate();
    }

    public void setTypefaces(Typeface typeface0) {
    }
}

