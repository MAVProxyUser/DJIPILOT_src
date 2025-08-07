package com.google.android.material.internal;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint.Style;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader.TileMode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable.ConstantState;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.ColorUtils;

public class CircularBorderDrawable extends Drawable {
    class CircularBorderState extends Drawable.ConstantState {
        private CircularBorderState(CircularBorderDrawable circularBorderDrawable0) {
        }

        CircularBorderState(CircularBorderDrawable circularBorderDrawable0, com.google.android.material.internal.CircularBorderDrawable.1 circularBorderDrawable$10) {
        }

        @Override  // android.graphics.drawable.Drawable$ConstantState
        public int getChangingConfigurations() {
        }

        @Override  // android.graphics.drawable.Drawable$ConstantState
        public Drawable newDrawable() {
        }
    }

    private static final float DRAW_STROKE_WIDTH_MULTIPLE;
    private ColorStateList borderTint;
    float borderWidth;
    private int bottomInnerStrokeColor;
    private int bottomOuterStrokeColor;
    private int currentBorderTintColor;
    private boolean invalidateShader;
    final Paint paint;
    final Rect rect;
    final RectF rectF;
    private float rotation;
    final CircularBorderState state;
    private int topInnerStrokeColor;
    private int topOuterStrokeColor;

    public CircularBorderDrawable() {
        this.rect = new Rect();
        this.rectF = new RectF();
        this.state = new CircularBorderState(this, null);
        this.invalidateShader = true;
        this.paint = new Paint(1);
        this.paint.setStyle(Paint.Style.STROKE);
    }

    private Shader createGradientShader() {
        this.copyBounds(this.rect);
        float f = this.borderWidth / ((float)this.rect.height());
        int[] arr_v = {ColorUtils.Kkkkkkk(this.topOuterStrokeColor, this.currentBorderTintColor), ColorUtils.Kkkkkkk(this.topInnerStrokeColor, this.currentBorderTintColor), ColorUtils.Kkkkkkk(ColorUtils.Kkkk(this.topInnerStrokeColor, 0), this.currentBorderTintColor), ColorUtils.Kkkkkkk(ColorUtils.Kkkk(this.bottomInnerStrokeColor, 0), this.currentBorderTintColor), ColorUtils.Kkkkkkk(this.bottomInnerStrokeColor, this.currentBorderTintColor), ColorUtils.Kkkkkkk(this.bottomOuterStrokeColor, this.currentBorderTintColor)};
        return new LinearGradient(0.0f, ((float)this.rect.top), 0.0f, ((float)this.rect.bottom), arr_v, new float[]{0.0f, f, 0.5f, 0.5f, 1.0f - f, 1.0f}, Shader.TileMode.CLAMP);
    }

    @Override  // android.graphics.drawable.Drawable
    public void draw(Canvas canvas0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
    }

    @Override  // android.graphics.drawable.Drawable
    public int getOpacity() {
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect0) {
    }

    @Override  // android.graphics.drawable.Drawable
    public boolean isStateful() {
    }

    @Override  // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect0) {
    }

    @Override  // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] arr_v) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setAlpha(int v) {
    }

    public void setBorderTint(ColorStateList colorStateList0) {
        if(colorStateList0 != null) {
            this.currentBorderTintColor = colorStateList0.getColorForState(this.getState(), this.currentBorderTintColor);
        }
        this.borderTint = colorStateList0;
        this.invalidateShader = true;
        this.invalidateSelf();
    }

    public void setBorderWidth(float f) {
    }

    @Override  // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter0) {
    }

    public void setGradientColors(int v, int v1, int v2, int v3) {
    }

    public final void setRotation(float f) {
    }

    class com.google.android.material.internal.CircularBorderDrawable.1 {
    }

}

