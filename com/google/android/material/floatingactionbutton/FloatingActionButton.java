package com.google.android.material.floatingactionbutton;

import android.animation.Animator.AnimatorListener;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageHelper;
import androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior;
import androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.TintableBackgroundView;
import androidx.core.widget.TintableImageSourceView;
import com.google.android.material.animation.MotionSpec;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.expandable.ExpandableTransformationWidget;
import com.google.android.material.expandable.ExpandableWidgetHelper;
import com.google.android.material.internal.VisibilityAwareImageButton;
import com.google.android.material.shadow.ShadowViewDelegate;

public class FloatingActionButton extends VisibilityAwareImageButton implements TintableBackgroundView, TintableImageSourceView, ExpandableTransformationWidget {
    public static class BaseBehavior extends Behavior {
        private static final boolean AUTO_HIDE_DEFAULT;
        private boolean autoHideEnabled;
        private OnVisibilityChangedListener internalAutoHideListener;
        private Rect tmpRect;

        public BaseBehavior() {
        }

        public BaseBehavior(Context context0, AttributeSet attributeSet0) {
        }

        @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        public boolean getInsetDodgeRect(CoordinatorLayout coordinatorLayout0, View view0, Rect rect0) {
        }

        public boolean getInsetDodgeRect(CoordinatorLayout coordinatorLayout0, FloatingActionButton floatingActionButton0, Rect rect0) {
        }

        public boolean isAutoHideEnabled() {
        }

        private static boolean isBottomSheet(View view0) {
        }

        private void offsetIfNeeded(CoordinatorLayout coordinatorLayout0, FloatingActionButton floatingActionButton0) {
        }

        @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        public void onAttachedToLayoutParams(LayoutParams coordinatorLayout$LayoutParams0) {
            if(coordinatorLayout$LayoutParams0.Iv == 0) {
                coordinatorLayout$LayoutParams0.Iv = 80;
            }
        }

        @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout0, View view0, View view1) {
            return this.onDependentViewChanged(coordinatorLayout0, ((FloatingActionButton)view0), view1);
        }

        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout0, FloatingActionButton floatingActionButton0, View view0) {
            if((view0 instanceof AppBarLayout)) {
                this.updateFabVisibilityForAppBarLayout(coordinatorLayout0, ((AppBarLayout)view0), floatingActionButton0);
                return false;
            }
            if(BaseBehavior.isBottomSheet(view0)) {
                this.updateFabVisibilityForBottomSheet(view0, floatingActionButton0);
            }
            return false;
        }

        @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, View view0, int v) {
            return this.onLayoutChild(coordinatorLayout0, ((FloatingActionButton)view0), v);
        }

        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, FloatingActionButton floatingActionButton0, int v) {
        }

        public void setAutoHideEnabled(boolean z) {
            this.autoHideEnabled = z;
        }

        public void setInternalAutoHideListener(OnVisibilityChangedListener floatingActionButton$OnVisibilityChangedListener0) {
        }

        private boolean shouldUpdateVisibility(View view0, FloatingActionButton floatingActionButton0) {
        }

        private boolean updateFabVisibilityForAppBarLayout(CoordinatorLayout coordinatorLayout0, AppBarLayout appBarLayout0, FloatingActionButton floatingActionButton0) {
        }

        private boolean updateFabVisibilityForBottomSheet(View view0, FloatingActionButton floatingActionButton0) {
        }
    }

    public static class com.google.android.material.floatingactionbutton.FloatingActionButton.Behavior extends BaseBehavior {
        public com.google.android.material.floatingactionbutton.FloatingActionButton.Behavior() {
        }

        public com.google.android.material.floatingactionbutton.FloatingActionButton.Behavior(Context context0, AttributeSet attributeSet0) {
        }

        @Override  // com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior
        public boolean getInsetDodgeRect(CoordinatorLayout coordinatorLayout0, FloatingActionButton floatingActionButton0, Rect rect0) {
            return super.getInsetDodgeRect(coordinatorLayout0, floatingActionButton0, rect0);
        }

        @Override  // com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior
        public boolean isAutoHideEnabled() {
        }

        @Override  // com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior
        public void onAttachedToLayoutParams(LayoutParams coordinatorLayout$LayoutParams0) {
            super.onAttachedToLayoutParams(coordinatorLayout$LayoutParams0);
        }

        @Override  // com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior
        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout0, FloatingActionButton floatingActionButton0, View view0) {
        }

        @Override  // com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior
        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, FloatingActionButton floatingActionButton0, int v) {
        }

        @Override  // com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior
        public void setAutoHideEnabled(boolean z) {
        }

        @Override  // com.google.android.material.floatingactionbutton.FloatingActionButton$BaseBehavior
        public void setInternalAutoHideListener(OnVisibilityChangedListener floatingActionButton$OnVisibilityChangedListener0) {
        }
    }

    public static abstract class OnVisibilityChangedListener {
        public void onHidden(FloatingActionButton floatingActionButton0) {
        }

        public void onShown(FloatingActionButton floatingActionButton0) {
        }
    }

    class ShadowDelegateImpl implements ShadowViewDelegate {
        ShadowDelegateImpl(FloatingActionButton floatingActionButton0) {
        }

        @Override  // com.google.android.material.shadow.ShadowViewDelegate
        public float getRadius() {
        }

        @Override  // com.google.android.material.shadow.ShadowViewDelegate
        public boolean isCompatPaddingEnabled() {
            return FloatingActionButton.this.compatPadding;
        }

        @Override  // com.google.android.material.shadow.ShadowViewDelegate
        public void setBackgroundDrawable(Drawable drawable0) {
        }

        @Override  // com.google.android.material.shadow.ShadowViewDelegate
        public void setShadowPadding(int v, int v1, int v2, int v3) {
        }
    }

    public @interface Size {
    }

    private static final int AUTO_MINI_LARGEST_SCREEN_WIDTH;
    private static final String EXPANDABLE_WIDGET_HELPER_KEY;
    private static final String LOG_TAG;
    public static final int NO_CUSTOM_SIZE;
    public static final int SIZE_AUTO;
    public static final int SIZE_MINI;
    public static final int SIZE_NORMAL;
    private ColorStateList backgroundTint;
    private PorterDuff.Mode backgroundTintMode;
    private int borderWidth;
    boolean compatPadding;
    private int customSize;
    private final ExpandableWidgetHelper expandableWidgetHelper;
    private final AppCompatImageHelper imageHelper;
    private PorterDuff.Mode imageMode;
    private int imagePadding;
    private ColorStateList imageTint;
    private FloatingActionButtonImpl impl;
    private int maxImageSize;
    private ColorStateList rippleColor;
    final Rect shadowPadding;
    private int size;
    private final Rect touchArea;

    public FloatingActionButton(Context context0) {
    }

    public FloatingActionButton(Context context0, AttributeSet attributeSet0) {
    }

    public FloatingActionButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    static int access$000(FloatingActionButton floatingActionButton0) {
    }

    static void access$101(FloatingActionButton floatingActionButton0, Drawable drawable0) {
    }

    public void addOnHideAnimationListener(Animator.AnimatorListener animator$AnimatorListener0) {
    }

    public void addOnShowAnimationListener(Animator.AnimatorListener animator$AnimatorListener0) {
    }

    public void clearCustomSize() {
        this.setCustomSize(0);
    }

    private FloatingActionButtonImpl createImpl() {
    }

    @Override  // android.widget.ImageView
    protected void drawableStateChanged() {
    }

    @Override  // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.backgroundTint;
    }

    @Override  // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.backgroundTintMode;
    }

    public float getCompatElevation() {
        return this.getImpl().getElevation();
    }

    public float getCompatHoveredFocusedTranslationZ() {
    }

    public float getCompatPressedTranslationZ() {
    }

    public Drawable getContentBackground() {
    }

    public boolean getContentRect(Rect rect0) {
    }

    public int getCustomSize() {
        return this.customSize;
    }

    @Override  // com.google.android.material.expandable.ExpandableTransformationWidget
    public int getExpandedComponentIdHint() {
    }

    public MotionSpec getHideMotionSpec() {
    }

    private FloatingActionButtonImpl getImpl() {
    }

    public void getMeasuredContentRect(Rect rect0) {
    }

    public int getRippleColor() {
    }

    public ColorStateList getRippleColorStateList() {
    }

    public MotionSpec getShowMotionSpec() {
    }

    public int getSize() {
    }

    private int getSizeDimension(int v) {
    }

    int getSizeDimension() {
    }

    @Override  // androidx.core.view.TintableBackgroundView
    public ColorStateList getSupportBackgroundTintList() {
    }

    @Override  // androidx.core.view.TintableBackgroundView
    public PorterDuff.Mode getSupportBackgroundTintMode() {
    }

    @Override  // androidx.core.widget.TintableImageSourceView
    public ColorStateList getSupportImageTintList() {
    }

    @Override  // androidx.core.widget.TintableImageSourceView
    public PorterDuff.Mode getSupportImageTintMode() {
    }

    public boolean getUseCompatPadding() {
    }

    public void hide() {
        this.hide(null);
    }

    public void hide(OnVisibilityChangedListener floatingActionButton$OnVisibilityChangedListener0) {
        this.hide(floatingActionButton$OnVisibilityChangedListener0, true);
    }

    void hide(OnVisibilityChangedListener floatingActionButton$OnVisibilityChangedListener0, boolean z) {
    }

    @Override  // com.google.android.material.expandable.ExpandableWidget
    public boolean isExpanded() {
    }

    public boolean isOrWillBeHidden() {
    }

    public boolean isOrWillBeShown() {
    }

    @Override  // android.widget.ImageView
    public void jumpDrawablesToCurrentState() {
    }

    private void offsetRectWithShadow(Rect rect0) {
        rect0.left += this.shadowPadding.left;
        rect0.top += this.shadowPadding.top;
        rect0.right -= this.shadowPadding.right;
        rect0.bottom -= this.shadowPadding.bottom;
    }

    private void onApplySupportImageTint() {
    }

    @Override  // android.widget.ImageView
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.getImpl().onAttachedToWindow();
    }

    @Override  // android.widget.ImageView
    protected void onDetachedFromWindow() {
    }

    @Override  // android.widget.ImageView
    protected void onMeasure(int v, int v1) {
    }

    @Override  // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable0) {
    }

    @Override  // android.view.View
    protected Parcelable onSaveInstanceState() {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    public void removeOnHideAnimationListener(Animator.AnimatorListener animator$AnimatorListener0) {
        this.getImpl().removeOnHideAnimationListener(animator$AnimatorListener0);
    }

    public void removeOnShowAnimationListener(Animator.AnimatorListener animator$AnimatorListener0) {
    }

    private static int resolveAdjustedSize(int v, int v1) {
    }

    @Override  // android.view.View
    public void setBackgroundColor(int v) {
    }

    @Override  // android.view.View
    public void setBackgroundDrawable(Drawable drawable0) {
    }

    @Override  // android.view.View
    public void setBackgroundResource(int v) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override  // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList0) {
    }

    @Override  // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }

    public void setCompatElevation(float f) {
    }

    public void setCompatElevationResource(int v) {
    }

    public void setCompatHoveredFocusedTranslationZ(float f) {
        this.getImpl().setHoveredFocusedTranslationZ(f);
    }

    public void setCompatHoveredFocusedTranslationZResource(int v) {
    }

    public void setCompatPressedTranslationZ(float f) {
    }

    public void setCompatPressedTranslationZResource(int v) {
        this.setCompatPressedTranslationZ(this.getResources().getDimension(v));
    }

    public void setCustomSize(int v) {
        if(v >= 0) {
            this.customSize = v;
            return;
        }
        throw new IllegalArgumentException("Custom size must be non-negative");
    }

    @Override  // com.google.android.material.expandable.ExpandableWidget
    public boolean setExpanded(boolean z) {
    }

    @Override  // com.google.android.material.expandable.ExpandableTransformationWidget
    public void setExpandedComponentIdHint(int v) {
    }

    public void setHideMotionSpec(MotionSpec motionSpec0) {
    }

    public void setHideMotionSpecResource(int v) {
        this.setHideMotionSpec(MotionSpec.createFromResource(this.getContext(), v));
    }

    @Override  // android.widget.ImageView
    public void setImageDrawable(Drawable drawable0) {
    }

    @Override  // android.widget.ImageView
    public void setImageResource(int v) {
    }

    public void setRippleColor(int v) {
    }

    public void setRippleColor(ColorStateList colorStateList0) {
    }

    public void setShowMotionSpec(MotionSpec motionSpec0) {
        this.getImpl().setShowMotionSpec(motionSpec0);
    }

    public void setShowMotionSpecResource(int v) {
    }

    public void setSize(int v) {
    }

    @Override  // androidx.core.view.TintableBackgroundView
    public void setSupportBackgroundTintList(ColorStateList colorStateList0) {
        this.setBackgroundTintList(colorStateList0);
    }

    @Override  // androidx.core.view.TintableBackgroundView
    public void setSupportBackgroundTintMode(PorterDuff.Mode porterDuff$Mode0) {
        this.setBackgroundTintMode(porterDuff$Mode0);
    }

    @Override  // androidx.core.widget.TintableImageSourceView
    public void setSupportImageTintList(ColorStateList colorStateList0) {
    }

    @Override  // androidx.core.widget.TintableImageSourceView
    public void setSupportImageTintMode(PorterDuff.Mode porterDuff$Mode0) {
    }

    public void setUseCompatPadding(boolean z) {
        if(this.compatPadding != z) {
            this.compatPadding = z;
            this.getImpl().onCompatShadowChanged();
        }
    }

    public void show() {
    }

    public void show(OnVisibilityChangedListener floatingActionButton$OnVisibilityChangedListener0) {
    }

    void show(OnVisibilityChangedListener floatingActionButton$OnVisibilityChangedListener0, boolean z) {
    }

    private InternalVisibilityChangedListener wrapOnVisibilityChangedListener(OnVisibilityChangedListener floatingActionButton$OnVisibilityChangedListener0) {

        class com.google.android.material.floatingactionbutton.FloatingActionButton.1 implements InternalVisibilityChangedListener {
            final OnVisibilityChangedListener val$listener;

            com.google.android.material.floatingactionbutton.FloatingActionButton.1(FloatingActionButton floatingActionButton0, OnVisibilityChangedListener floatingActionButton$OnVisibilityChangedListener0) {
            }

            @Override  // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$InternalVisibilityChangedListener
            public void onHidden() {
            }

            @Override  // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl$InternalVisibilityChangedListener
            public void onShown() {
            }
        }

    }
}

