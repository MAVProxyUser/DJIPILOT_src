package com.mapbox.android.gestures;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import java.util.Set;

public abstract class ProgressiveGesture extends MultiFingerGesture {
    private final Set hWT;
    private boolean hXw;
    private boolean hXx;
    VelocityTracker velocityTracker;
    float velocityX;
    float velocityY;

    public ProgressiveGesture(Context context0, AndroidGesturesManager androidGesturesManager0) {
    }

    @Override  // com.mapbox.android.gestures.MultiFingerGesture
    protected boolean Kkkkkkkkkkkkkkkkkkk(MotionEvent motionEvent0) {
        int v = motionEvent0.getActionMasked();
        if(v == 0) {
            this.reset();
        }
        else {
            switch(v) {
                case 3: 
                case 5: 
                case 6: {
                    this.reset();
                }
            }
        }
        if(this.hXx) {
            this.hXx = false;
            this.reset();
            this.con();
        }
        VelocityTracker velocityTracker0 = this.velocityTracker;
        if(velocityTracker0 != null) {
            velocityTracker0.addMovement(this.Rs());
        }
        boolean z = super.Kkkkkkkkkkkkkkkkkkk(motionEvent0);
        switch(v) {
            case 1: 
            case 6: {
                if(this.hXl.size() < this.coo() && (this.hXw)) {
                    this.con();
                    return true;
                }
                return z;
            }
            default: {
                if(v == 3 && (this.hXw)) {
                    this.con();
                    return true;
                }
                return z;
            }
        }
    }

    protected void coJ() {
    }

    Set coK() {
    }

    protected abstract Set coj();

    protected void con() {
    }

    public void interrupt() {
    }

    public boolean isInProgress() {
        return this.hXw;
    }

    @Override  // com.mapbox.android.gestures.BaseGesture
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if(!z) {
            this.interrupt();
        }
    }
}

