package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

class ViewOffsetBehavior extends Behavior {
    private int tempLeftRightOffset;
    private int tempTopBottomOffset;
    private ViewOffsetHelper viewOffsetHelper;

    public ViewOffsetBehavior() {
    }

    public ViewOffsetBehavior(Context context0, AttributeSet attributeSet0) {
    }

    public int getLeftAndRightOffset() {
        return this.viewOffsetHelper == null ? 0 : this.viewOffsetHelper.getLeftAndRightOffset();
    }

    public int getTopAndBottomOffset() {
    }

    protected void layoutChild(CoordinatorLayout coordinatorLayout0, View view0, int v) {
        coordinatorLayout0.onLayoutChild(view0, v);
    }

    @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout0, View view0, int v) {
    }

    public boolean setLeftAndRightOffset(int v) {
    }

    public boolean setTopAndBottomOffset(int v) {
    }
}

