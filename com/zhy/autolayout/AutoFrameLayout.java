package com.zhy.autolayout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import com.zhy.autolayout.utils.AutoLayoutHelper.AutoLayoutParams;
import com.zhy.autolayout.utils.AutoLayoutHelper;

public class AutoFrameLayout extends FrameLayout {
    public static class LayoutParams extends FrameLayout.LayoutParams implements AutoLayoutParams {
        private AutoLayoutInfo cho;

        public LayoutParams(int v, int v1) {
        }

        public LayoutParams(int v, int v1, int v2) {
        }

        public LayoutParams(Context context0, AttributeSet attributeSet0) {
        }

        public LayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        }

        public LayoutParams(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0) {
        }

        public LayoutParams(FrameLayout.LayoutParams frameLayout$LayoutParams0) {
        }

        public LayoutParams(LayoutParams autoFrameLayout$LayoutParams0) {
        }

        @Override  // com.zhy.autolayout.utils.AutoLayoutHelper$AutoLayoutParams
        public AutoLayoutInfo Rv() {
        }
    }

    private final AutoLayoutHelper chn;

    public AutoFrameLayout(Context context0) {
    }

    public AutoFrameLayout(Context context0, AttributeSet attributeSet0) {
    }

    public AutoFrameLayout(Context context0, AttributeSet attributeSet0, int v) {
    }

    public AutoFrameLayout(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    public LayoutParams Wwwwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet0) {
    }

    @Override  // android.widget.FrameLayout
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
    }

    @Override  // android.widget.FrameLayout
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
    }

    @Override  // android.widget.FrameLayout
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
        super.onLayout(z, v, v1, v2, v3);
    }

    @Override  // android.widget.FrameLayout
    protected void onMeasure(int v, int v1) {
    }
}

