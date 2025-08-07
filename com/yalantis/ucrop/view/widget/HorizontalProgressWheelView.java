package com.yalantis.ucrop.view.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

public class HorizontalProgressWheelView extends View {
    public interface ScrollingListener {
        void cLN();

        void cLO();

        void onScroll(float arg1, float arg2);
    }

    private float iQA;
    private int iQB;
    private final Rect iQq;
    private ScrollingListener iQt;
    private float iQu;
    private Paint iQv;
    private int iQw;
    private int iQx;
    private int iQy;
    private boolean iQz;

    public HorizontalProgressWheelView(Context context0) {
    }

    public HorizontalProgressWheelView(Context context0, AttributeSet attributeSet0) {
    }

    public HorizontalProgressWheelView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public HorizontalProgressWheelView(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MotionEvent motionEvent0, float f) {
    }

    private void init() {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    public void setMiddleLineColor(int v) {
        this.iQB = v;
        this.invalidate();
    }

    public void setScrollingListener(ScrollingListener horizontalProgressWheelView$ScrollingListener0) {
    }
}

