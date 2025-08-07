package com.google.android.material.shadow;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.appcompat.graphics.drawable.DrawableWrapper;
import androidx.core.content.ContextCompat;
import com.google.android.material.R.color;

public class ShadowDrawableWrapper extends DrawableWrapper {
    static final double COS_45;
    static final float SHADOW_BOTTOM_SCALE;
    static final float SHADOW_HORIZ_SCALE;
    static final float SHADOW_MULTIPLIER;
    static final float SHADOW_TOP_SCALE;
    private boolean addPaddingForCorners;
    final RectF contentBounds;
    float cornerRadius;
    final Paint cornerShadowPaint;
    Path cornerShadowPath;
    private boolean dirty;
    final Paint edgeShadowPaint;
    float maxShadowSize;
    private boolean printedShadowClipWarning;
    float rawMaxShadowSize;
    float rawShadowSize;
    private float rotation;
    private final int shadowEndColor;
    private final int shadowMiddleColor;
    float shadowSize;
    private final int shadowStartColor;

    static {
        ShadowDrawableWrapper.COS_45 = 0.707107;
    }

    public ShadowDrawableWrapper(Context context0, Drawable drawable0, float f, float f1, float f2) {
        super(drawable0);
        this.dirty = true;
        this.addPaddingForCorners = true;
        this.printedShadowClipWarning = false;
        this.shadowStartColor = ContextCompat.Wwwwwwwwwwwwwwwww(context0, color.design_fab_shadow_start_color);
        this.shadowMiddleColor = ContextCompat.Wwwwwwwwwwwwwwwww(context0, color.design_fab_shadow_mid_color);
        this.shadowEndColor = ContextCompat.Wwwwwwwwwwwwwwwww(context0, color.design_fab_shadow_end_color);
        this.cornerShadowPaint = new Paint(5);
        this.cornerShadowPaint.setStyle(Paint.Style.FILL);
        this.cornerRadius = (float)Math.round(f);
        this.contentBounds = new RectF();
        this.edgeShadowPaint = new Paint(this.cornerShadowPaint);
        this.edgeShadowPaint.setAntiAlias(false);
        this.setShadowSize(f1, f2);
    }

    private void buildComponents(Rect rect0) {
    }

    private void buildShadowCorners() {
    }

    public static float calculateHorizontalPadding(float f, float f1, boolean z) {
    }

    public static float calculateVerticalPadding(float f, float f1, boolean z) {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableWrapper
    public void draw(Canvas canvas0) {
    }

    private void drawShadow(Canvas canvas0) {
    }

    public float getCornerRadius() {
    }

    public float getMaxShadowSize() {
    }

    public float getMinHeight() {
    }

    public float getMinWidth() {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableWrapper
    public int getOpacity() {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableWrapper
    public boolean getPadding(Rect rect0) {
    }

    public float getShadowSize() {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableWrapper
    public void onBoundsChange(Rect rect0) {
    }

    public void setAddPaddingForCorners(boolean z) {
    }

    @Override  // androidx.appcompat.graphics.drawable.DrawableWrapper
    public void setAlpha(int v) {
        super.setAlpha(v);
        this.cornerShadowPaint.setAlpha(v);
        this.edgeShadowPaint.setAlpha(v);
    }

    public void setCornerRadius(float f) {
    }

    public void setMaxShadowSize(float f) {
    }

    public final void setRotation(float f) {
    }

    public void setShadowSize(float f) {
    }

    public void setShadowSize(float f, float f1) {
    }

    private static int toEven(float f) {
    }
}

