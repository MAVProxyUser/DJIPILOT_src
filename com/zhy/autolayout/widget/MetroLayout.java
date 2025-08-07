package com.zhy.autolayout.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import com.zhy.autolayout.AutoLayoutInfo;
import com.zhy.autolayout.utils.AutoLayoutHelper.AutoLayoutParams;
import com.zhy.autolayout.utils.AutoLayoutHelper;
import java.util.List;

public class MetroLayout extends ViewGroup {
    public static class LayoutParams extends ViewGroup.MarginLayoutParams implements AutoLayoutParams {
        private AutoLayoutInfo cho;

        public LayoutParams(int v, int v1) {
        }

        public LayoutParams(Context context0, AttributeSet attributeSet0) {
            super(context0, attributeSet0);
            this.cho = AutoLayoutHelper.Wwwwwwwwwwwwwwwww(context0, attributeSet0);
        }

        public LayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        }

        public LayoutParams(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0) {
        }

        public LayoutParams(LayoutParams metroLayout$LayoutParams0) {
        }

        @Override  // com.zhy.autolayout.utils.AutoLayoutHelper$AutoLayoutParams
        public AutoLayoutInfo Rv() {
        }
    }

    static class MetroBlock {
        int left;
        int top;
        int width;

        private MetroBlock() {
        }

        MetroBlock(com.zhy.autolayout.widget.MetroLayout.1 metroLayout$10) {
        }
    }

    private final AutoLayoutHelper chn;
    private List iRw;
    private int iRx;

    public MetroLayout(Context context0, AttributeSet attributeSet0) {
    }

    public LayoutParams Wwwwwwwwwwwwwwwwwww(AttributeSet attributeSet0) {
    }

    private void cMG() {
    }

    private void cMH() {
    }

    private void cMI() {
    }

    private MetroBlock co(View view0) {
    }

    @Override  // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
    }

    @Override  // android.view.ViewGroup
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
    }

    class com.zhy.autolayout.widget.MetroLayout.1 {
    }

}

