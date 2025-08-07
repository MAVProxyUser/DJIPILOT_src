package com.google.android.material.appbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.math.MathUtils;
import java.util.List;

abstract class HeaderScrollingViewBehavior extends ViewOffsetBehavior {
    private int overlayTop;
    final Rect tempRect1;
    final Rect tempRect2;
    private int verticalLayoutGap;

    public HeaderScrollingViewBehavior() {
    }

    public HeaderScrollingViewBehavior(Context context0, AttributeSet attributeSet0) {
    }

    abstract View findFirstDependency(List arg1);

    final int getOverlapPixelsForOffset(View view0) {
        if(this.overlayTop != 0) {
            int v = this.overlayTop;
            return MathUtils.clamp(((int)(this.getOverlapRatioForOffset(view0) * ((float)v))), 0, v);
        }
        return 0;
    }

    float getOverlapRatioForOffset(View view0) {
    }

    public final int getOverlayTop() {
    }

    int getScrollRange(View view0) {
        return view0.getMeasuredHeight();
    }

    final int getVerticalLayoutGap() {
    }

    @Override  // com.google.android.material.appbar.ViewOffsetBehavior
    protected void layoutChild(CoordinatorLayout coordinatorLayout0, View view0, int v) {
    }

    @Override  // androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior
    public boolean onMeasureChild(CoordinatorLayout coordinatorLayout0, View view0, int v, int v1, int v2, int v3) {
    }

    private static int resolveGravity(int v) {
    }

    public final void setOverlayTop(int v) {
    }
}

