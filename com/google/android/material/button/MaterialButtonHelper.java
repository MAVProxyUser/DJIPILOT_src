package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build.VERSION;
import androidx.core.graphics.drawable.DrawableCompat;

class MaterialButtonHelper {
    private static final float CORNER_RADIUS_ADJUSTMENT;
    private static final int DEFAULT_BACKGROUND_COLOR;
    private static final boolean IS_LOLLIPOP;
    private GradientDrawable backgroundDrawableLollipop;
    private boolean backgroundOverwritten;
    private ColorStateList backgroundTint;
    private PorterDuff.Mode backgroundTintMode;
    private final Rect bounds;
    private final Paint buttonStrokePaint;
    private GradientDrawable colorableBackgroundDrawableCompat;
    private int cornerRadius;
    private int insetBottom;
    private int insetLeft;
    private int insetRight;
    private int insetTop;
    private GradientDrawable maskDrawableLollipop;
    private final MaterialButton materialButton;
    private final RectF rectF;
    private ColorStateList rippleColor;
    private GradientDrawable rippleDrawableCompat;
    private ColorStateList strokeColor;
    private GradientDrawable strokeDrawableLollipop;
    private int strokeWidth;
    private Drawable tintableBackgroundDrawableCompat;
    private Drawable tintableRippleDrawableCompat;

    static {
        MaterialButtonHelper.IS_LOLLIPOP = Build.VERSION.SDK_INT >= 21;
    }

    public MaterialButtonHelper(MaterialButton materialButton0) {
        this.buttonStrokePaint = new Paint(1);
        this.bounds = new Rect();
        this.rectF = new RectF();
        this.backgroundOverwritten = false;
        this.materialButton = materialButton0;
    }

    private Drawable createBackgroundCompat() {
    }

    private Drawable createBackgroundLollipop() {
    }

    void drawStroke(Canvas canvas0) {
    }

    int getCornerRadius() {
    }

    ColorStateList getRippleColor() {
        return this.rippleColor;
    }

    ColorStateList getStrokeColor() {
    }

    int getStrokeWidth() {
    }

    ColorStateList getSupportBackgroundTintList() {
    }

    PorterDuff.Mode getSupportBackgroundTintMode() {
    }

    boolean isBackgroundOverwritten() {
    }

    public void loadFromAttributes(TypedArray typedArray0) {
    }

    void setBackgroundColor(int v) {
        if(MaterialButtonHelper.IS_LOLLIPOP) {
            GradientDrawable gradientDrawable0 = this.backgroundDrawableLollipop;
            if(gradientDrawable0 != null) {
                gradientDrawable0.setColor(v);
                return;
            }
        }
        if(!MaterialButtonHelper.IS_LOLLIPOP) {
            GradientDrawable gradientDrawable1 = this.colorableBackgroundDrawableCompat;
            if(gradientDrawable1 != null) {
                gradientDrawable1.setColor(v);
            }
        }
    }

    void setBackgroundOverwritten() {
    }

    void setCornerRadius(int v) {
    }

    void setRippleColor(ColorStateList colorStateList0) {
    }

    void setStrokeColor(ColorStateList colorStateList0) {
    }

    void setStrokeWidth(int v) {
    }

    void setSupportBackgroundTintList(ColorStateList colorStateList0) {
        if(this.backgroundTint != colorStateList0) {
            this.backgroundTint = colorStateList0;
            if(MaterialButtonHelper.IS_LOLLIPOP) {
                this.updateTintAndTintModeLollipop();
                return;
            }
            Drawable drawable0 = this.tintableBackgroundDrawableCompat;
            if(drawable0 != null) {
                DrawableCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(drawable0, this.backgroundTint);
            }
        }
    }

    void setSupportBackgroundTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }

    private GradientDrawable unwrapBackgroundDrawable() {
    }

    private GradientDrawable unwrapStrokeDrawable() {
    }

    void updateMaskBounds(int v, int v1) {
    }

    private void updateStroke() {
    }

    private void updateTintAndTintModeLollipop() {
    }

    private InsetDrawable wrapDrawableWithInset(Drawable drawable0) {
    }
}

