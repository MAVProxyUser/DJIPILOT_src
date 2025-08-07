package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.HorizontalScrollView;

public class LeftSliderToDeleteItemView extends HorizontalScrollView {
    public interface LeftSlideToDeleteViewListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LeftSliderToDeleteItemView arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LeftSliderToDeleteItemView arg1);
    }

    private View fVB;
    private int fVC;
    private boolean fVD;
    private boolean fVE;
    private LeftSlideToDeleteViewListener fVF;

    public LeftSliderToDeleteItemView(Context context0) {
    }

    public LeftSliderToDeleteItemView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public LeftSliderToDeleteItemView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void bvQ() {
    }

    public void bvR() {
    }

    @Override  // android.widget.HorizontalScrollView
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.widget.HorizontalScrollView
    protected void onMeasure(int v, int v1) {
    }

    @Override  // android.view.View
    protected void onScrollChanged(int v, int v1, int v2, int v3) {
        super.onScrollChanged(v, v1, v2, v3);
        this.fVB.setTranslationX(1.0f);
    }

    @Override  // android.widget.HorizontalScrollView
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    public void setSlideToDeleteViewListener(LeftSlideToDeleteViewListener leftSliderToDeleteItemView$LeftSlideToDeleteViewListener0) {
        this.fVF = leftSliderToDeleteItemView$LeftSlideToDeleteViewListener0;
    }
}

