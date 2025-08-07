package com.dji.industry.pilot.flightbase.setting.rc.calibration.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

public class DJICalProgressBar extends View {
    private int ekA;
    private Paint ekB;
    private int ekz;
    private int mBgColor;
    private int mColor;
    private int mDividerWidth;
    private int mLineWidth;
    private Paint mPaint;
    private int orientation;
    private int pX;
    private int pY;

    public DJICalProgressBar(Context context0) {
        this(context0, null);
    }

    public DJICalProgressBar(Context context0, AttributeSet attributeSet0) {
    }

    public DJICalProgressBar(Context context0, AttributeSet attributeSet0, int v) {
    }

    public DJICalProgressBar(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    public void Mmm(int v, int v1) {
        this.pX = v;
        this.pY = v1;
        this.invalidate();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0) {
    }

    private void init() {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }
}

