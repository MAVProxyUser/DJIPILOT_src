package com.dji.industry.pandora.uikit.gesture;

import android.content.Context;
import android.view.MotionEvent;

public abstract class BaseGestureDetector {
    protected boolean cgK;
    protected MotionEvent cgL;
    protected MotionEvent cgM;
    protected float cgN;
    protected float cgO;
    protected long cgP;
    protected static final float cgQ;
    protected static final float cgR;
    protected final Context mContext;

    public BaseGestureDetector(Context context0) {
    }

    protected void HN() {
        MotionEvent motionEvent0 = this.cgL;
        if(motionEvent0 != null) {
            motionEvent0.recycle();
            this.cgL = null;
        }
        MotionEvent motionEvent1 = this.cgM;
        if(motionEvent1 != null) {
            motionEvent1.recycle();
            this.cgM = null;
        }
        this.cgK = false;
    }

    public float Ri() {
    }

    public float Rj() {
    }

    public MotionEvent Rk() {
    }

    protected void Wwwwwwwwwwwwwwww(MotionEvent motionEvent0) {
        MotionEvent motionEvent1 = this.cgL;
        MotionEvent motionEvent2 = this.cgM;
        if(motionEvent2 != null) {
            motionEvent2.recycle();
            this.cgM = null;
        }
        if(motionEvent0 != null && motionEvent1 != null) {
            this.cgM = MotionEvent.obtain(motionEvent0);
            this.cgP = motionEvent0.getEventTime() - motionEvent1.getEventTime();
            this.cgN = motionEvent0.getPressure(motionEvent0.getActionIndex());
            this.cgO = motionEvent1.getPressure(motionEvent1.getActionIndex());
        }
    }

    protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, MotionEvent arg2);

    protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, MotionEvent arg2);

    public long getEventTime() {
    }

    public long getTimeDelta() {
    }

    public boolean isInProgress() {
    }

    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }
}

