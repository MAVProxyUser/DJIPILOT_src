package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable.ClassLoaderCreator;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout.AttachedBehavior;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R.attr;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.util.ArrayList;
import java.util.List;

public class BottomAppBar extends Toolbar implements AttachedBehavior {
    public static class Behavior extends HideBottomViewOnScrollBehavior {
        private final Rect fabContentRect;

        public Behavior() {
        }

        public Behavior(Context context0, AttributeSet attributeSet0) {
        }

        @Override  // com.google.android.material.behavior.HideBottomViewOnScrollBehavior
        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, View view0, int v) {
            return this.onLayoutChild(coordinatorLayout0, ((BottomAppBar)view0), v);
        }

        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, BottomAppBar bottomAppBar0, int v) {
        }

        @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
        public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, View view2, int v, int v1) {
        }

        public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout0, BottomAppBar bottomAppBar0, View view0, View view1, int v, int v1) {
            return (bottomAppBar0.getHideOnScroll()) && (super.onStartNestedScroll(coordinatorLayout0, bottomAppBar0, view0, view1, v, v1));
        }

        @Override  // com.google.android.material.behavior.HideBottomViewOnScrollBehavior
        public void slideDown(View view0) {
        }

        protected void slideDown(BottomAppBar bottomAppBar0) {
        }

        @Override  // com.google.android.material.behavior.HideBottomViewOnScrollBehavior
        public void slideUp(View view0) {
        }

        protected void slideUp(BottomAppBar bottomAppBar0) {
        }

        private boolean updateFabPositionAndVisibility(FloatingActionButton floatingActionButton0, BottomAppBar bottomAppBar0) {
        }
    }

    public @interface FabAlignmentMode {
    }

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR;
        int fabAlignmentMode;
        boolean fabAttached;

        static {
        }

        public SavedState(Parcel parcel0, ClassLoader classLoader0) {
        }

        public SavedState(Parcelable parcelable0) {
        }

        @Override  // androidx.customview.view.AbsSavedState
        public void writeToParcel(Parcel parcel0, int v) {
        }

        final class com.google.android.material.bottomappbar.BottomAppBar.SavedState.1 implements Parcelable.ClassLoaderCreator {
            public SavedState createFromParcel(Parcel parcel0) {
            }

            public SavedState createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$ClassLoaderCreator
            public Object createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
            }

            public SavedState[] newArray(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        }

    }

    private static final long ANIMATION_DURATION;
    public static final int FAB_ALIGNMENT_MODE_CENTER;
    public static final int FAB_ALIGNMENT_MODE_END;
    private Animator attachAnimator;
    private int fabAlignmentMode;
    AnimatorListenerAdapter fabAnimationListener;
    private boolean fabAttached;
    private final int fabOffsetEndMode;
    private boolean hideOnScroll;
    private final MaterialShapeDrawable materialShapeDrawable;
    private Animator menuAnimator;
    private Animator modeAnimator;
    private final BottomAppBarTopEdgeTreatment topEdgeTreatment;

    public BottomAppBar(Context context0) {
    }

    public BottomAppBar(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, attr.bottomAppBarStyle);
    }

    public BottomAppBar(Context context0, AttributeSet attributeSet0, int v) {
    }

    static Animator access$002(BottomAppBar bottomAppBar0, Animator animator0) {
    }

    static BottomAppBarTopEdgeTreatment access$100(BottomAppBar bottomAppBar0) {
        return bottomAppBar0.topEdgeTreatment;
    }

    static void access$1000(BottomAppBar bottomAppBar0, FloatingActionButton floatingActionButton0) {
    }

    static FloatingActionButton access$1100(BottomAppBar bottomAppBar0) {
        return bottomAppBar0.findDependentFab();
    }

    static boolean access$1200(BottomAppBar bottomAppBar0) {
    }

    static void access$1300(BottomAppBar bottomAppBar0) {
    }

    static float access$1400(BottomAppBar bottomAppBar0) {
        return bottomAppBar0.getFabTranslationY();
    }

    static MaterialShapeDrawable access$200(BottomAppBar bottomAppBar0) {
    }

    static Animator access$302(BottomAppBar bottomAppBar0, Animator animator0) {
    }

    static void access$400(BottomAppBar bottomAppBar0, ActionMenuView actionMenuView0, int v, boolean z) {
    }

    static Animator access$502(BottomAppBar bottomAppBar0, Animator animator0) {
    }

    static boolean access$600(BottomAppBar bottomAppBar0) {
    }

    static void access$700(BottomAppBar bottomAppBar0, boolean z) {
    }

    static int access$800(BottomAppBar bottomAppBar0) {
    }

    static void access$900(BottomAppBar bottomAppBar0, int v, boolean z) {
    }

    private void addFabAnimationListeners(FloatingActionButton floatingActionButton0) {
        this.removeFabAnimationListeners(floatingActionButton0);
        floatingActionButton0.addOnHideAnimationListener(this.fabAnimationListener);
        floatingActionButton0.addOnShowAnimationListener(this.fabAnimationListener);
    }

    private void cancelAnimations() {
    }

    private void createCradleShapeAnimation(boolean z, List list0) {
        if(z) {
            float f = this.getFabTranslationX();
            this.topEdgeTreatment.setHorizontalOffset(f);
        }
        ValueAnimator valueAnimator0 = ValueAnimator.ofFloat(new float[]{this.materialShapeDrawable.getInterpolation(), (z ? 1.0f : 0.0f)});
        valueAnimator0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator0) {
                BottomAppBar.access$200(BottomAppBar.this).setInterpolation(((Float)valueAnimator0.getAnimatedValue()).floatValue());
            }
        });
        valueAnimator0.setDuration(300L);
        list0.add(valueAnimator0);
    }

    private void createCradleTranslationAnimation(int v, List list0) {
        if(!this.fabAttached) {
            return;
        }
        ValueAnimator valueAnimator0 = ValueAnimator.ofFloat(new float[]{this.topEdgeTreatment.getHorizontalOffset(), ((float)this.getFabTranslationX(v))});
        valueAnimator0.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator0) {
            }
        });
        valueAnimator0.setDuration(300L);
        list0.add(valueAnimator0);
    }

    private void createFabTranslationXAnimation(int v, List list0) {
    }

    private void createFabTranslationYAnimation(boolean z, List list0) {
    }

    private void createMenuViewTranslationAnimation(int v, boolean z, List list0) {
        ActionMenuView actionMenuView0 = this.getActionMenuView();
        if(actionMenuView0 == null) {
            return;
        }
        ObjectAnimator objectAnimator0 = ObjectAnimator.ofFloat(actionMenuView0, "alpha", new float[]{1.0f});
        if(((this.fabAttached) || (z) && (this.isVisibleFab())) && (this.fabAlignmentMode == 1 || v == 1)) {
            ObjectAnimator objectAnimator1 = ObjectAnimator.ofFloat(actionMenuView0, "alpha", new float[]{0.0f});
            objectAnimator1.addListener(new AnimatorListenerAdapter(actionMenuView0, v, z) {
                public boolean cancelled;
                final ActionMenuView val$actionMenuView;
                final boolean val$targetAttached;
                final int val$targetMode;

                @Override  // android.animation.AnimatorListenerAdapter
                public void onAnimationCancel(Animator animator0) {
                }

                @Override  // android.animation.AnimatorListenerAdapter
                public void onAnimationEnd(Animator animator0) {
                }
            });
            AnimatorSet animatorSet0 = new AnimatorSet();
            animatorSet0.setDuration(150L);
            animatorSet0.playSequentially(new Animator[]{objectAnimator1, objectAnimator0});
            list0.add(animatorSet0);
        }
        else if((actionMenuView0.getAlpha() < 1.0f)) {
            list0.add(objectAnimator0);
            return;
        }
    }

    private FloatingActionButton findDependentFab() {
        if(!(this.getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for(Object object0: ((CoordinatorLayout)this.getParent()).getDependents(this)) {
            View view0 = (View)object0;
            if(!(view0 instanceof FloatingActionButton)) {
                continue;
            }
            return (FloatingActionButton)view0;
        }
        return null;
    }

    private ActionMenuView getActionMenuView() {
    }

    public ColorStateList getBackgroundTint() {
    }

    @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$AttachedBehavior
    public androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior getBehavior() {
    }

    public float getCradleVerticalOffset() {
        return this.topEdgeTreatment.getCradleVerticalOffset();
    }

    public int getFabAlignmentMode() {
        return this.fabAlignmentMode;
    }

    public float getFabCradleMargin() {
    }

    public float getFabCradleRoundedCornerRadius() {
    }

    private float getFabTranslationX() {
    }

    private int getFabTranslationX(int v) {
    }

    private float getFabTranslationY() {
    }

    private float getFabTranslationY(boolean z) {
    }

    public boolean getHideOnScroll() {
    }

    private boolean isAnimationRunning() {
    }

    private boolean isVisibleFab() {
    }

    private void maybeAnimateAttachChange(boolean z) {

        class com.google.android.material.bottomappbar.BottomAppBar.5 extends AnimatorListenerAdapter {
            com.google.android.material.bottomappbar.BottomAppBar.5(BottomAppBar bottomAppBar0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }
        }

    }

    private void maybeAnimateMenuView(int v, boolean z) {

        class com.google.android.material.bottomappbar.BottomAppBar.3 extends AnimatorListenerAdapter {
            com.google.android.material.bottomappbar.BottomAppBar.3(BottomAppBar bottomAppBar0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }
        }

    }

    private void maybeAnimateModeChange(int v) {
        if(this.fabAlignmentMode != v && (ViewCompat.Illll(this))) {
            Animator animator0 = this.modeAnimator;
            if(animator0 != null) {
                animator0.cancel();
            }
            ArrayList arrayList0 = new ArrayList();
            this.createCradleTranslationAnimation(v, arrayList0);
            this.createFabTranslationXAnimation(v, arrayList0);
            AnimatorSet animatorSet0 = new AnimatorSet();
            animatorSet0.playTogether(arrayList0);
            this.modeAnimator = animatorSet0;
            this.modeAnimator.addListener(new AnimatorListenerAdapter() {
                @Override  // android.animation.AnimatorListenerAdapter
                public void onAnimationEnd(Animator animator0) {
                    BottomAppBar.access$002(BottomAppBar.this, null);
                }
            });
            this.modeAnimator.start();
        }
    }

    @Override  // androidx.appcompat.widget.Toolbar
    public void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // androidx.appcompat.widget.Toolbar
    public void onRestoreInstanceState(Parcelable parcelable0) {
        if(!(parcelable0 instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable0);
            return;
        }
        super.onRestoreInstanceState(((SavedState)parcelable0).getSuperState());
        this.fabAlignmentMode = ((SavedState)parcelable0).fabAlignmentMode;
        this.fabAttached = ((SavedState)parcelable0).fabAttached;
    }

    @Override  // androidx.appcompat.widget.Toolbar
    public Parcelable onSaveInstanceState() {
    }

    private void removeFabAnimationListeners(FloatingActionButton floatingActionButton0) {
    }

    public void replaceMenu(int v) {
    }

    public void setBackgroundTint(ColorStateList colorStateList0) {
    }

    public void setCradleVerticalOffset(float f) {
    }

    private void setCutoutState() {
        float f = this.getFabTranslationX();
        this.topEdgeTreatment.setHorizontalOffset(f);
        FloatingActionButton floatingActionButton0 = this.findDependentFab();
        float f1 = !this.fabAttached || !this.isVisibleFab() ? 0.0f : 1.0f;
        this.materialShapeDrawable.setInterpolation(f1);
        if(floatingActionButton0 != null) {
            floatingActionButton0.setTranslationY(this.getFabTranslationY());
            floatingActionButton0.setTranslationX(this.getFabTranslationX());
        }
        ActionMenuView actionMenuView0 = this.getActionMenuView();
        if(actionMenuView0 != null) {
            actionMenuView0.setAlpha(1.0f);
            if(!this.isVisibleFab()) {
                this.translateActionMenuView(actionMenuView0, 0, false);
                return;
            }
            this.translateActionMenuView(actionMenuView0, this.fabAlignmentMode, this.fabAttached);
        }
    }

    public void setFabAlignmentMode(int v) {
        this.maybeAnimateModeChange(v);
        this.maybeAnimateMenuView(v, this.fabAttached);
        this.fabAlignmentMode = v;
    }

    public void setFabCradleMargin(float f) {
    }

    public void setFabCradleRoundedCornerRadius(float f) {
    }

    void setFabDiameter(int v) {
    }

    public void setHideOnScroll(boolean z) {
    }

    @Override  // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence0) {
    }

    @Override  // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence0) {
    }

    private void translateActionMenuView(ActionMenuView actionMenuView0, int v, boolean z) {
    }

    class com.google.android.material.bottomappbar.BottomAppBar.7 extends AnimatorListenerAdapter {
        com.google.android.material.bottomappbar.BottomAppBar.7(BottomAppBar bottomAppBar0) {
        }

        @Override  // android.animation.AnimatorListenerAdapter
        public void onAnimationStart(Animator animator0) {
        }
    }

}

