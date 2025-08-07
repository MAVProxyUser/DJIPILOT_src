package com.google.android.material.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

public class BaselineLayout extends ViewGroup {
    private int baseline;

    public BaselineLayout(Context context0) {
        super(context0, null, 0);
        this.baseline = -1;
    }

    public BaselineLayout(Context context0, AttributeSet attributeSet0) {
    }

    public BaselineLayout(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // android.view.View
    public int getBaseline() {
    }

    @Override  // android.view.ViewGroup
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
        int v4 = this.getChildCount();
        int v5 = this.getPaddingLeft();
        int v6 = v2 - v - this.getPaddingRight() - v5;
        int v7 = this.getPaddingTop();
        for(int v8 = 0; v8 < v4; ++v8) {
            View view0 = this.getChildAt(v8);
            if(view0.getVisibility() != 8) {
                int v9 = view0.getMeasuredWidth();
                int v10 = view0.getMeasuredHeight();
                int v11 = (v6 - v9) / 2 + v5;
                int v12 = this.baseline == -1 || view0.getBaseline() == -1 ? v7 : this.baseline + v7 - view0.getBaseline();
                view0.layout(v11, v12, v9 + v11, v10 + v12);
            }
        }
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }
}

