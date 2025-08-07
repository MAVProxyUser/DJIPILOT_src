package com.dji.industry.pilot.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.MeasureSpec;
import android.view.View;

public class RangeSeekBar extends View {
    public interface OnChangedListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RangeSeekBar arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RangeSeekBar arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RangeSeekBar arg1, int arg2, int arg3, boolean arg4);
    }

    protected int Dv;
    protected Drawable cgi;
    protected int dPb;
    protected int fIt;
    protected Drawable gIO;
    protected Drawable gIP;
    protected Drawable gIQ;
    protected int gIR;
    protected float gIS;
    protected float gIT;
    protected int gIU;
    protected int gIV;
    protected float gIW;
    protected float gIX;
    protected Drawable gIY;
    protected Rect gIZ;
    protected OnChangedListener gJa;

    public RangeSeekBar(Context context0) {
    }

    public RangeSeekBar(Context context0, AttributeSet attributeSet0) {
    }

    public RangeSeekBar(Context context0, AttributeSet attributeSet0, int v) {
    }

    private Rect Kkk(Drawable drawable0) {
    }

    protected void Kkkkkkkkkkkkkkkkkkkkk(Canvas canvas0) {
    }

    protected void Kkkkkkkkkkkkkkkkkkkkkk(Canvas canvas0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ValueAnimator valueAnimator0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ValueAnimator valueAnimator0) {
    }

    protected int ap(float f) {
    }

    private void bPF() {
    }

    private void bPG() {
    }

    public int getLeftValue() {
    }

    public int getMax() {
        return this.dPb;
    }

    public int getMin() {
        return this.fIt;
    }

    public OnChangedListener getOnChangedListener() {
    }

    public int getRightValue() {
    }

    public static void lambda$Y-2wTBtF0zVlj3PDOa_Ei-AcIo0(RangeSeekBar rangeSeekBar0, ValueAnimator valueAnimator0) {
    }

    public static void lambda$xUwTpV0_ppqbpoBkL6AHSYGLZoY(RangeSeekBar rangeSeekBar0, ValueAnimator valueAnimator0) {
    }

    private void lw(boolean z) {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    @Override  // android.view.View
    protected void onMeasure(int v, int v1) {
        int v5;
        int v2 = this.gIR;
        int v3 = View.MeasureSpec.getSize(v1);
        int v4 = View.MeasureSpec.getMode(v1);
        if(v4 == 0x40000000) {
            v5 = View.MeasureSpec.makeMeasureSpec(v3, 0x40000000);
        }
        else {
            if(v4 != 0x80000000) {
            }
            else if(v3 < v2) {
                v2 = v3;
            }
            v5 = View.MeasureSpec.makeMeasureSpec(v2, 0x40000000);
        }
        View.MeasureSpec.getSize(v);
        super.onMeasure(v, v5);
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    public void setLeftValue(int v) {
    }

    public void setMax(int v) {
    }

    public void setMin(int v) {
    }

    public void setOnChangedListener(OnChangedListener rangeSeekBar$OnChangedListener0) {
        this.gJa = rangeSeekBar$OnChangedListener0;
    }

    public void setRightValue(int v) {
    }

    protected int xH(int v) {
    }

    public void xI(int v) {
    }

    public void xJ(int v) {
    }
}

