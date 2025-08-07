package com.dji.industry.pilot.flightbase.setting.rc.calibration.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint.FontMetricsInt;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;

public class DJIStickCircleView extends View {
    private int aMF;
    private int aMG;
    private Paint ekB;
    private int ekC;
    private int ekD;
    private int ekE;
    private int ekF;
    private int ekG;
    private Paint ekH;
    private Paint ekI;
    private int ekz;
    private int mBgColor;
    private int mColor;
    private int mLineWidth;
    private Paint mPaint;
    private int pX;
    private int pY;

    public DJIStickCircleView(Context context0) {
    }

    public DJIStickCircleView(Context context0, AttributeSet attributeSet0) {
    }

    public DJIStickCircleView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public DJIStickCircleView(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super(context0, attributeSet0, v, v1);
        this.ekC = 50;
        this.ekD = 60;
        this.ekE = 10;
        this.mLineWidth = 3;
        this.ekz = 12;
        this.ekF = 50;
        this.ekG = 6;
        this.mBgColor = Color.parseColor("#727272");
        this.mColor = Color.parseColor("#00d8ff");
        this.pX = 0;
        this.aMF = 0;
        this.pY = 0;
        this.aMG = 0;
        this.init();
    }

    public void Wwwwwwwwwww(int v, int v1, int v2, int v3) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, int v, int v1, int v2, Paint paint0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, int v, int v1, int v2, Paint paint0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, int v, int v1, int v2, Paint paint0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, int v, int v1, int v2, Paint paint0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, String s, Rect rect0) {
        Paint.FontMetricsInt paint$FontMetricsInt0 = this.ekB.getFontMetricsInt();
        int v = (rect0.bottom + rect0.top - paint$FontMetricsInt0.bottom - paint$FontMetricsInt0.top) / 2;
        canvas0.drawText(s, ((float)rect0.centerX()), ((float)v), this.ekB);
    }

    private void init() {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }
}

