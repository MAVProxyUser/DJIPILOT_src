package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver.OnPreDrawListener;
import androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.expandable.ExpandableWidget;

public abstract class ExpandableBehavior extends Behavior {
    private static final int STATE_COLLAPSED;
    private static final int STATE_EXPANDED;
    private static final int STATE_UNINITIALIZED;
    private int currentState;

    public ExpandableBehavior() {
    }

    public ExpandableBehavior(Context context0, AttributeSet attributeSet0) {
    }

    static int access$000(ExpandableBehavior expandableBehavior0) {
        return expandableBehavior0.currentState;
    }

    private boolean didStateChange(boolean z) {
    }

    protected ExpandableWidget findExpandableWidget(CoordinatorLayout coordinatorLayout0, View view0) {
    }

    public static ExpandableBehavior from(View view0, Class class0) {
    }

    @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
    public abstract boolean layoutDependsOn(CoordinatorLayout arg1, View arg2, View arg3);

    @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
    public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout0, View view0, View view1) {
    }

    protected abstract boolean onExpandedStateChange(View arg1, View arg2, boolean arg3, boolean arg4);

    @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, View view0, int v) {

        class com.google.android.material.transformation.ExpandableBehavior.1 implements ViewTreeObserver.OnPreDrawListener {
            final View val$child;
            final ExpandableWidget val$dep;
            final int val$expectedState;

            com.google.android.material.transformation.ExpandableBehavior.1(View view0, int v, ExpandableWidget expandableWidget0) {
                ExpandableBehavior.this = expandableBehavior0;
                this.val$child = view0;
                this.val$expectedState = v;
                this.val$dep = expandableWidget0;
                super();
            }

            @Override  // android.view.ViewTreeObserver$OnPreDrawListener
            public boolean onPreDraw() {
            }
        }

    }
}

