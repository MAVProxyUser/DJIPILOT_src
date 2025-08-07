package com.google.android.material.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewCompat;

public class FlowLayout extends ViewGroup {
    private int itemSpacing;
    private int lineSpacing;
    private boolean singleLine;

    public FlowLayout(Context context0) {
    }

    public FlowLayout(Context context0, AttributeSet attributeSet0) {
    }

    public FlowLayout(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.singleLine = false;
        this.loadFromAttributes(context0, attributeSet0);
    }

    public FlowLayout(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    protected int getItemSpacing() {
    }

    protected int getLineSpacing() {
    }

    private static int getMeasuredDimension(int v, int v1, int v2) {
    }

    protected boolean isSingleLine() {
        return this.singleLine;
    }

    private void loadFromAttributes(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // android.view.ViewGroup
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
        int v13;
        int v12;
        if(this.getChildCount() == 0) {
            return;
        }
        int v4 = ViewCompat.Kkkkkkkkkkkkkkkkkkkk(this) == 1 ? 1 : 0;
        int v5 = v4 == 0 ? this.getPaddingLeft() : this.getPaddingRight();
        int v6 = v4 == 0 ? this.getPaddingRight() : this.getPaddingLeft();
        int v7 = this.getPaddingTop();
        int v8 = v2 - v - v6;
        int v9 = v5;
        int v10 = v7;
        for(int v11 = 0; v11 < this.getChildCount(); ++v11) {
            View view0 = this.getChildAt(v11);
            if(view0.getVisibility() != 8) {
                ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
                if((viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams)) {
                    v12 = MarginLayoutParamsCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0));
                    v13 = MarginLayoutParamsCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0));
                }
                else {
                    v13 = 0;
                    v12 = 0;
                }
                int v14 = v9 + v12 + view0.getMeasuredWidth();
                if(!this.singleLine && v14 > v8) {
                    v10 = v7 + this.lineSpacing;
                    v9 = v5;
                }
                int v15 = v9 + v12;
                int v16 = view0.getMeasuredWidth() + v15;
                int v17 = view0.getMeasuredHeight() + v10;
                if(v4 == 0) {
                    view0.layout(v15, v10, v16, v17);
                }
                else {
                    view0.layout(v8 - v16, v10, v8 - v9 - v12, v17);
                }
                v9 += v12 + v13 + view0.getMeasuredWidth() + this.itemSpacing;
                v7 = v17;
            }
        }
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    protected void setItemSpacing(int v) {
    }

    protected void setLineSpacing(int v) {
    }

    public void setSingleLine(boolean z) {
    }
}

