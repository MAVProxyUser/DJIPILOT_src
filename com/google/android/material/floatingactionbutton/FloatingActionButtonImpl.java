package com.google.android.material.floatingactionbutton;

import android.animation.Animator.AnimatorListener;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.ViewTreeObserver.OnPreDrawListener;
import androidx.core.graphics.drawable.DrawableCompat;
import com.google.android.material.R.animator;
import com.google.android.material.animation.MotionSpec;
import com.google.android.material.internal.CircularBorderDrawable;
import com.google.android.material.internal.StateListAnimator;
import com.google.android.material.internal.VisibilityAwareImageButton;
import com.google.android.material.ripple.RippleUtils;
import com.google.android.material.shadow.ShadowDrawableWrapper;
import com.google.android.material.shadow.ShadowViewDelegate;
import java.util.ArrayList;

class FloatingActionButtonImpl {
    class DisabledElevationAnimation extends ShadowAnimatorImpl {
        DisabledElevationAnimation(FloatingActionButtonImpl floatingActionButtonImpl0) {
        }

        @Override  // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ShadowAnimatorImpl
        protected float getTargetShadowSize() {
        }
    }

    class ElevateToHoveredFocusedTranslationZAnimation extends ShadowAnimatorImpl {
        ElevateToHoveredFocusedTranslationZAnimation(FloatingActionButtonImpl floatingActionButtonImpl0) {
        }

        @Override  // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ShadowAnimatorImpl
        protected float getTargetShadowSize() {
        }
    }

    class ElevateToPressedTranslationZAnimation extends ShadowAnimatorImpl {
        ElevateToPressedTranslationZAnimation(FloatingActionButtonImpl floatingActionButtonImpl0) {
        }

        @Override  // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ShadowAnimatorImpl
        protected float getTargetShadowSize() {
        }
    }

    interface InternalVisibilityChangedListener {
        void onHidden();

        void onShown();
    }

    class ResetElevationAnimation extends ShadowAnimatorImpl {
        ResetElevationAnimation() {
            super(floatingActionButtonImpl0, null);
        }

        @Override  // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$ShadowAnimatorImpl
        protected float getTargetShadowSize() {
        }
    }

    abstract class ShadowAnimatorImpl extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {
        private float shadowSizeEnd;
        private float shadowSizeStart;
        private boolean validValues;

        private ShadowAnimatorImpl() {
        }

        ShadowAnimatorImpl(FloatingActionButtonImpl floatingActionButtonImpl0, com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.1 floatingActionButtonImpl$10) {
        }

        protected abstract float getTargetShadowSize();

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationEnd(Animator animator0) {
        }

        @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator0) {
        }
    }

    static final int ANIM_STATE_HIDING;
    static final int ANIM_STATE_NONE;
    static final int ANIM_STATE_SHOWING;
    static final long ELEVATION_ANIM_DELAY;
    static final long ELEVATION_ANIM_DURATION;
    static final TimeInterpolator ELEVATION_ANIM_INTERPOLATOR;
    static final int[] EMPTY_STATE_SET;
    static final int[] ENABLED_STATE_SET;
    static final int[] FOCUSED_ENABLED_STATE_SET;
    private static final float HIDE_ICON_SCALE;
    private static final float HIDE_OPACITY;
    private static final float HIDE_SCALE;
    static final int[] HOVERED_ENABLED_STATE_SET;
    static final int[] HOVERED_FOCUSED_ENABLED_STATE_SET;
    static final int[] PRESSED_ENABLED_STATE_SET;
    private static final float SHOW_ICON_SCALE;
    private static final float SHOW_OPACITY;
    private static final float SHOW_SCALE;
    int animState;
    CircularBorderDrawable borderDrawable;
    Drawable contentBackground;
    Animator currentAnimator;
    private MotionSpec defaultHideMotionSpec;
    private MotionSpec defaultShowMotionSpec;
    float elevation;
    private ArrayList hideListeners;
    MotionSpec hideMotionSpec;
    float hoveredFocusedTranslationZ;
    float imageMatrixScale;
    int maxImageSize;
    private ViewTreeObserver.OnPreDrawListener preDrawListener;
    float pressedTranslationZ;
    Drawable rippleDrawable;
    private float rotation;
    ShadowDrawableWrapper shadowDrawable;
    final ShadowViewDelegate shadowViewDelegate;
    Drawable shapeDrawable;
    private ArrayList showListeners;
    MotionSpec showMotionSpec;
    private final StateListAnimator stateListAnimator;
    private final Matrix tmpMatrix;
    private final Rect tmpRect;
    private final RectF tmpRectF1;
    private final RectF tmpRectF2;
    final VisibilityAwareImageButton view;

    static {
    }

    FloatingActionButtonImpl(VisibilityAwareImageButton visibilityAwareImageButton0, ShadowViewDelegate shadowViewDelegate0) {
    }

    public void addOnHideAnimationListener(Animator.AnimatorListener animator$AnimatorListener0) {
        if(this.hideListeners == null) {
            this.hideListeners = new ArrayList();
        }
        this.hideListeners.add(animator$AnimatorListener0);
    }

    void addOnShowAnimationListener(Animator.AnimatorListener animator$AnimatorListener0) {
    }

    private void calculateImageMatrixFromScale(float f, Matrix matrix0) {
    }

    private AnimatorSet createAnimator(MotionSpec motionSpec0, float f, float f1, float f2) {
    }

    CircularBorderDrawable createBorderDrawable(int v, ColorStateList colorStateList0) {
    }

    private ValueAnimator createElevationAnimator(ShadowAnimatorImpl floatingActionButtonImpl$ShadowAnimatorImpl0) {
    }

    GradientDrawable createShapeDrawable() {
    }

    private void ensurePreDrawListener() {

        class com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.3 implements ViewTreeObserver.OnPreDrawListener {
            com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.3(FloatingActionButtonImpl floatingActionButtonImpl0) {
            }

            @Override  // android.view.ViewTreeObserver$OnPreDrawListener
            public boolean onPreDraw() {
            }
        }

    }

    final Drawable getContentBackground() {
    }

    private MotionSpec getDefaultHideMotionSpec() {
        if(this.defaultHideMotionSpec == null) {
            this.defaultHideMotionSpec = MotionSpec.createFromResource(this.view.getContext(), animator.design_fab_hide_motion_spec);
        }
        return this.defaultHideMotionSpec;
    }

    private MotionSpec getDefaultShowMotionSpec() {
    }

    float getElevation() {
        return this.elevation;
    }

    final MotionSpec getHideMotionSpec() {
        return this.hideMotionSpec;
    }

    float getHoveredFocusedTranslationZ() {
        return this.hoveredFocusedTranslationZ;
    }

    void getPadding(Rect rect0) {
        this.shadowDrawable.getPadding(rect0);
    }

    float getPressedTranslationZ() {
    }

    final MotionSpec getShowMotionSpec() {
    }

    void hide(InternalVisibilityChangedListener floatingActionButtonImpl$InternalVisibilityChangedListener0, boolean z) {

        class com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.1 extends AnimatorListenerAdapter {
            private boolean cancelled;
            final boolean val$fromUser;
            final InternalVisibilityChangedListener val$listener;

            com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.1(FloatingActionButtonImpl floatingActionButtonImpl0, boolean z, InternalVisibilityChangedListener floatingActionButtonImpl$InternalVisibilityChangedListener0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationCancel(Animator animator0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationStart(Animator animator0) {
            }
        }

    }

    boolean isOrWillBeHidden() {
    }

    boolean isOrWillBeShown() {
    }

    void jumpDrawableToCurrentState() {
    }

    CircularBorderDrawable newCircularDrawable() {
        return new CircularBorderDrawable();
    }

    GradientDrawable newGradientDrawableForShape() {
    }

    void onAttachedToWindow() {
    }

    void onCompatShadowChanged() {
    }

    void onDetachedFromWindow() {
    }

    void onDrawableStateChanged(int[] arr_v) {
        this.stateListAnimator.setState(arr_v);
    }

    void onElevationsChanged(float f, float f1, float f2) {
    }

    void onPaddingUpdated(Rect rect0) {
    }

    void onPreDraw() {
    }

    public void removeOnHideAnimationListener(Animator.AnimatorListener animator$AnimatorListener0) {
    }

    void removeOnShowAnimationListener(Animator.AnimatorListener animator$AnimatorListener0) {
    }

    boolean requirePreDrawListener() {
    }

    void setBackgroundDrawable(ColorStateList colorStateList0, PorterDuff.Mode porterDuff$Mode0, ColorStateList colorStateList1, int v) {
        Drawable[] arr_drawable;
        this.shapeDrawable = DrawableCompat.Wwwwwwwww(this.createShapeDrawable());
        DrawableCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.shapeDrawable, colorStateList0);
        if(porterDuff$Mode0 != null) {
            DrawableCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.shapeDrawable, porterDuff$Mode0);
        }
        this.rippleDrawable = DrawableCompat.Wwwwwwwww(this.createShapeDrawable());
        DrawableCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.rippleDrawable, RippleUtils.convertToRippleDrawableColor(colorStateList1));
        if(v > 0) {
            this.borderDrawable = this.createBorderDrawable(v, colorStateList0);
            arr_drawable = new Drawable[]{this.borderDrawable, this.shapeDrawable, this.rippleDrawable};
        }
        else {
            this.borderDrawable = null;
            arr_drawable = new Drawable[]{this.shapeDrawable, this.rippleDrawable};
        }
        this.contentBackground = new LayerDrawable(arr_drawable);
        this.shadowDrawable = new ShadowDrawableWrapper(this.view.getContext(), this.contentBackground, this.shadowViewDelegate.getRadius(), this.elevation, this.elevation + this.pressedTranslationZ);
        this.shadowDrawable.setAddPaddingForCorners(false);
        this.shadowViewDelegate.setBackgroundDrawable(this.shadowDrawable);
    }

    void setBackgroundTintList(ColorStateList colorStateList0) {
    }

    void setBackgroundTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }

    final void setElevation(float f) {
    }

    final void setHideMotionSpec(MotionSpec motionSpec0) {
    }

    final void setHoveredFocusedTranslationZ(float f) {
    }

    final void setImageMatrixScale(float f) {
        this.imageMatrixScale = f;
        this.calculateImageMatrixFromScale(f, this.tmpMatrix);
        this.view.setImageMatrix(this.tmpMatrix);
    }

    final void setMaxImageSize(int v) {
    }

    final void setPressedTranslationZ(float f) {
    }

    void setRippleColor(ColorStateList colorStateList0) {
        Drawable drawable0 = this.rippleDrawable;
        if(drawable0 != null) {
            DrawableCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(drawable0, RippleUtils.convertToRippleDrawableColor(colorStateList0));
        }
    }

    final void setShowMotionSpec(MotionSpec motionSpec0) {
    }

    private boolean shouldAnimateVisibilityChange() {
    }

    void show(InternalVisibilityChangedListener floatingActionButtonImpl$InternalVisibilityChangedListener0, boolean z) {
        if(this.isOrWillBeShown()) {
            return;
        }
        Animator animator0 = this.currentAnimator;
        if(animator0 != null) {
            animator0.cancel();
        }
        if(this.shouldAnimateVisibilityChange()) {
            if(this.view.getVisibility() != 0) {
                this.view.setAlpha(0.0f);
                this.view.setScaleY(0.0f);
                this.view.setScaleX(0.0f);
                this.setImageMatrixScale(0.0f);
            }
            AnimatorSet animatorSet0 = this.createAnimator((this.showMotionSpec == null ? this.getDefaultShowMotionSpec() : this.showMotionSpec), 1.0f, 1.0f, 1.0f);
            animatorSet0.addListener(new AnimatorListenerAdapter(z, floatingActionButtonImpl$InternalVisibilityChangedListener0) {
                final boolean val$fromUser;
                final InternalVisibilityChangedListener val$listener;

                @Override  // android.animation.AnimatorListenerAdapter
                public void onAnimationEnd(Animator animator0) {
                    FloatingActionButtonImpl.this.animState = 0;
                    FloatingActionButtonImpl.this.currentAnimator = null;
                    InternalVisibilityChangedListener floatingActionButtonImpl$InternalVisibilityChangedListener0 = this.val$listener;
                    if(floatingActionButtonImpl$InternalVisibilityChangedListener0 != null) {
                        floatingActionButtonImpl$InternalVisibilityChangedListener0.onShown();
                    }
                }

                @Override  // android.animation.AnimatorListenerAdapter
                public void onAnimationStart(Animator animator0) {
                }
            });
            ArrayList arrayList0 = this.showListeners;
            if(arrayList0 != null) {
                for(Object object0: arrayList0) {
                    animatorSet0.addListener(((Animator.AnimatorListener)object0));
                }
            }
            animatorSet0.start();
            return;
        }
        this.view.internalSetVisibility(0, z);
        this.view.setAlpha(1.0f);
        this.view.setScaleY(1.0f);
        this.view.setScaleX(1.0f);
        this.setImageMatrixScale(1.0f);
        if(floatingActionButtonImpl$InternalVisibilityChangedListener0 != null) {
            floatingActionButtonImpl$InternalVisibilityChangedListener0.onShown();
        }
    }

    private void updateFromViewRotation() {
    }

    final void updateImageMatrixScale() {
    }

    final void updatePadding() {
    }
}

