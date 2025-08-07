package com.zhy.autolayout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.LinearLayout.LayoutParams;
import android.widget.LinearLayout;
import com.zhy.autolayout.utils.AutoLayoutHelper.AutoLayoutParams;
import com.zhy.autolayout.utils.AutoLayoutHelper;

public class AutoLinearLayout extends LinearLayout {
    public static class LayoutParams extends LinearLayout.LayoutParams implements AutoLayoutParams {
        private AutoLayoutInfo cho;

        public LayoutParams(int v, int v1) {
            super(v, v1);
        }

        public LayoutParams(Context context0, AttributeSet attributeSet0) {
        }

        public LayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
            super(viewGroup$LayoutParams0);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0) {
        }

        @Override  // com.zhy.autolayout.utils.AutoLayoutHelper$AutoLayoutParams
        public AutoLayoutInfo Rv() {
            return this.cho;
        }
    }

    private AutoLayoutHelper chn;

    public AutoLinearLayout(Context context0) {
        super(context0);
        this.chn = new AutoLayoutHelper(this);
    }

    public AutoLinearLayout(Context context0, AttributeSet attributeSet0) {
    }

    public AutoLinearLayout(Context context0, AttributeSet attributeSet0, int v) {
    }

    public AutoLinearLayout(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    public LayoutParams Wwwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet0) {
    }

    @Override  // android.widget.LinearLayout
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
    }

    @Override  // android.widget.LinearLayout
    public LinearLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
    }

    @Override  // android.widget.LinearLayout
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.widget.LinearLayout
    protected void onMeasure(int v, int v1) {
    }
}

