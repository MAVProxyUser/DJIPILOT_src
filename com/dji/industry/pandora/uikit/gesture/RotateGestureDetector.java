package com.dji.industry.pandora.uikit.gesture;

import android.content.Context;
import android.view.MotionEvent;

public class RotateGestureDetector extends TwoFingerGestureDetector {
    public interface OnRotateGestureListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RotateGestureDetector arg1);

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RotateGestureDetector arg1);

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RotateGestureDetector arg1);
    }

    public static class SimpleOnRotateGestureListener implements OnRotateGestureListener {
        @Override  // com.dji.industry.pandora.uikit.gesture.RotateGestureDetector$OnRotateGestureListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RotateGestureDetector rotateGestureDetector0) {
        }

        @Override  // com.dji.industry.pandora.uikit.gesture.RotateGestureDetector$OnRotateGestureListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RotateGestureDetector rotateGestureDetector0) {
        }

        @Override  // com.dji.industry.pandora.uikit.gesture.RotateGestureDetector$OnRotateGestureListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RotateGestureDetector rotateGestureDetector0) {
        }
    }

    private final OnRotateGestureListener cgY;
    private boolean cgZ;

    public RotateGestureDetector(Context context0, OnRotateGestureListener rotateGestureDetector$OnRotateGestureListener0) {
    }

    @Override  // com.dji.industry.pandora.uikit.gesture.BaseGestureDetector
    protected void HN() {
    }

    public float Rm() {
        return (float)((Math.atan2(this.chi, this.chh) - Math.atan2(this.chk, this.chj)) * 180.0 / 3.141593);
    }

    @Override  // com.dji.industry.pandora.uikit.gesture.TwoFingerGestureDetector
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, MotionEvent motionEvent0) {
    }

    @Override  // com.dji.industry.pandora.uikit.gesture.TwoFingerGestureDetector
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, MotionEvent motionEvent0) {
        switch(v) {
            case 2: {
                if(this.cgZ) {
                    this.cgZ = this.Wwwwwwwwwwwwww(motionEvent0);
                    if(!this.cgZ) {
                        this.cgK = this.cgY.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
                        return;
                    }
                }
                return;
            }
            case 5: {
                this.HN();
                this.cgL = MotionEvent.obtain(motionEvent0);
                this.cgP = 0L;
                this.Wwwwwwwwwwwwwwww(motionEvent0);
                this.cgZ = this.Wwwwwwwwwwwwww(motionEvent0);
                if(!this.cgZ) {
                    this.cgK = this.cgY.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
                    return;
                }
                return;
            }
            default: {
                return;
            }
        }
    }
}

