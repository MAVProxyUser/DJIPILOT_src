package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.view.View;
import com.google.android.material.internal.CircularBorderDrawable;
import com.google.android.material.internal.VisibilityAwareImageButton;
import com.google.android.material.shadow.ShadowViewDelegate;

class FloatingActionButtonImplLollipop extends FloatingActionButtonImpl {
    static class AlwaysStatefulGradientDrawable extends GradientDrawable {
        @Override  // android.graphics.drawable.GradientDrawable
        public boolean isStateful() {
        }
    }

    private InsetDrawable insetDrawable;

    FloatingActionButtonImplLollipop(VisibilityAwareImageButton visibilityAwareImageButton0, ShadowViewDelegate shadowViewDelegate0) {
    }

    private Animator createElevationAnimator(float f, float f1) {
        Animator animator0 = new AnimatorSet();
        ((AnimatorSet)animator0).play(ObjectAnimator.ofFloat(this.view, "elevation", new float[]{f}).setDuration(0L)).with(ObjectAnimator.ofFloat(this.view, View.TRANSLATION_Z, new float[]{f1}).setDuration(100L));
        ((AnimatorSet)animator0).setInterpolator(FloatingActionButtonImplLollipop.ELEVATION_ANIM_INTERPOLATOR);
        return animator0;
    }

    @Override  // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    public float getElevation() {
    }

    @Override  // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    void getPadding(Rect rect0) {
    }

    @Override  // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    void jumpDrawableToCurrentState() {
    }

    @Override  // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    CircularBorderDrawable newCircularDrawable() {
    }

    @Override  // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    GradientDrawable newGradientDrawableForShape() {
    }

    @Override  // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    void onCompatShadowChanged() {
    }

    @Override  // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    void onDrawableStateChanged(int[] arr_v) {
    }

    @Override  // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    void onElevationsChanged(float f, float f1, float f2) {
    }

    @Override  // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    void onPaddingUpdated(Rect rect0) {
        if(this.shadowViewDelegate.isCompatPaddingEnabled()) {
            this.insetDrawable = new InsetDrawable(this.rippleDrawable, rect0.left, rect0.top, rect0.right, rect0.bottom);
            this.shadowViewDelegate.setBackgroundDrawable(this.insetDrawable);
            return;
        }
        this.shadowViewDelegate.setBackgroundDrawable(this.rippleDrawable);
    }

    @Override  // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    boolean requirePreDrawListener() {
    }

    @Override  // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    void setBackgroundDrawable(ColorStateList colorStateList0, PorterDuff.Mode porterDuff$Mode0, ColorStateList colorStateList1, int v) {
    }

    @Override  // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    void setRippleColor(ColorStateList colorStateList0) {
    }
}

