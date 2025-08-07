package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

public class HideBottomViewOnScrollBehavior extends Behavior {
    protected static final int ENTER_ANIMATION_DURATION;
    protected static final int EXIT_ANIMATION_DURATION;
    private static final int STATE_SCROLLED_DOWN;
    private static final int STATE_SCROLLED_UP;
    private ViewPropertyAnimator currentAnimator;
    private int currentState;
    private int height;

    public HideBottomViewOnScrollBehavior() {
    }

    public HideBottomViewOnScrollBehavior(Context context0, AttributeSet attributeSet0) {
    }

    private void animateChildTo(View view0, int v, long v1, TimeInterpolator timeInterpolator0) {

        class com.google.android.material.behavior.HideBottomViewOnScrollBehavior.1 extends AnimatorListenerAdapter {
            com.google.android.material.behavior.HideBottomViewOnScrollBehavior.1(HideBottomViewOnScrollBehavior hideBottomViewOnScrollBehavior0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
                HideBottomViewOnScrollBehavior.this.currentAnimator = null;
            }
        }

    }

    @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, View view0, int v) {
    }

    @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
    public void onNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, int v, int v1, int v2, int v3) {
    }

    @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout0, View view0, View view1, View view2, int v) {
        return v == 2;
    }

    protected void slideDown(View view0) {
    }

    protected void slideUp(View view0) {
    }
}

