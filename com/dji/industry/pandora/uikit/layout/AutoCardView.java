package com.dji.industry.pandora.uikit.layout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.FrameLayout.LayoutParams;
import androidx.cardview.widget.CardView;
import com.zhy.autolayout.AutoLayoutInfo;
import com.zhy.autolayout.utils.AutoLayoutHelper.AutoLayoutParams;
import com.zhy.autolayout.utils.AutoLayoutHelper;

public class AutoCardView extends CardView {
    public static class LayoutParams extends FrameLayout.LayoutParams implements AutoLayoutParams {
        private AutoLayoutInfo cho;

        public LayoutParams(int v, int v1) {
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

    private final AutoLayoutHelper chn;

    public AutoCardView(Context context0) {
    }

    public AutoCardView(Context context0, AttributeSet attributeSet0) {
    }

    public AutoCardView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public LayoutParams Wwwwwwwwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet0) {
        return new LayoutParams(this.getContext(), attributeSet0);
    }

    @Override  // android.widget.FrameLayout
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwww(attributeSet0);
    }

    @Override  // android.widget.FrameLayout
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
    }

    @Override  // android.widget.FrameLayout
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // androidx.cardview.widget.CardView
    public void onMeasure(int v, int v1) {
    }
}

