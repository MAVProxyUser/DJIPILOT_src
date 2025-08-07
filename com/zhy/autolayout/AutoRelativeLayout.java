package com.zhy.autolayout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.RelativeLayout;
import com.zhy.autolayout.utils.AutoLayoutHelper.AutoLayoutParams;
import com.zhy.autolayout.utils.AutoLayoutHelper;

public class AutoRelativeLayout extends RelativeLayout {
    public static class LayoutParams extends RelativeLayout.LayoutParams implements AutoLayoutParams {
        private AutoLayoutInfo cho;

        public LayoutParams(int v, int v1) {
        }

        public LayoutParams(Context context0, AttributeSet attributeSet0) {
        }

        public LayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        }

        public LayoutParams(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0) {
            super(viewGroup$MarginLayoutParams0);
        }

        @Override  // com.zhy.autolayout.utils.AutoLayoutHelper$AutoLayoutParams
        public AutoLayoutInfo Rv() {
        }
    }

    private final AutoLayoutHelper chn;

    public AutoRelativeLayout(Context context0) {
        super(context0);
        this.chn = new AutoLayoutHelper(this);
    }

    public AutoRelativeLayout(Context context0, AttributeSet attributeSet0) {
    }

    public AutoRelativeLayout(Context context0, AttributeSet attributeSet0, int v) {
    }

    public AutoRelativeLayout(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    public LayoutParams Wwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet0) {
        return new LayoutParams(this.getContext(), attributeSet0);
    }

    @Override  // android.widget.RelativeLayout
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
    }

    @Override  // android.widget.RelativeLayout
    public RelativeLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
    }

    @Override  // android.widget.RelativeLayout
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.widget.RelativeLayout
    protected void onMeasure(int v, int v1) {
    }
}

