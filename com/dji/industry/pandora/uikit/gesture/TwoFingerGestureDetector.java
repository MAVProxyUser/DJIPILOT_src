package com.dji.industry.pandora.uikit.gesture;

import android.content.Context;
import android.view.MotionEvent;

public abstract class TwoFingerGestureDetector extends BaseGestureDetector {
    private final float che;
    private float chf;
    private float chg;
    protected float chh;
    protected float chi;
    protected float chj;
    protected float chk;
    private double chl;
    private double chm;

    public TwoFingerGestureDetector(Context context0) {
    }

    public double Rt() {
    }

    public double Ru() {
        if(this.chm == -1.0) {
            this.chm = Math.sqrt(this.chh * this.chh + this.chi * this.chi);
        }
        return this.chm;
    }

    protected boolean Wwwwwwwwwwwwww(MotionEvent motionEvent0) {
    }

    @Override  // com.dji.industry.pandora.uikit.gesture.BaseGestureDetector
    protected void Wwwwwwwwwwwwwwww(MotionEvent motionEvent0) {
    }

    protected static float Wwwwwwwwwwwwwwwwwwwwwwwwww(MotionEvent motionEvent0, int v) {
        float f = motionEvent0.getY() - motionEvent0.getRawY();
        return v >= motionEvent0.getPointerCount() ? 0.0f : motionEvent0.getY(v) + f;
    }

    protected static float Wwwwwwwwwwwwwwwwwwwwwwwwwww(MotionEvent motionEvent0, int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.gesture.BaseGestureDetector
    protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, MotionEvent arg2);

    @Override  // com.dji.industry.pandora.uikit.gesture.BaseGestureDetector
    protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, MotionEvent arg2);
}

