package com.dji.industry.pandora.uikit.gesture;

import android.content.Context;
import android.view.MotionEvent;

public class ShoveGestureDetector extends TwoFingerGestureDetector {
    public interface OnShoveGestureListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShoveGestureDetector arg1);

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShoveGestureDetector arg1);

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShoveGestureDetector arg1);
    }

    public static class SimpleOnShoveGestureListener implements OnShoveGestureListener {
        @Override  // com.dji.industry.pandora.uikit.gesture.ShoveGestureDetector$OnShoveGestureListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShoveGestureDetector shoveGestureDetector0) {
        }

        @Override  // com.dji.industry.pandora.uikit.gesture.ShoveGestureDetector$OnShoveGestureListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShoveGestureDetector shoveGestureDetector0) {
        }

        @Override  // com.dji.industry.pandora.uikit.gesture.ShoveGestureDetector$OnShoveGestureListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShoveGestureDetector shoveGestureDetector0) {
        }
    }

    private boolean cgZ;
    private float cha;
    private float chb;
    private final OnShoveGestureListener chc;

    public ShoveGestureDetector(Context context0, OnShoveGestureListener shoveGestureDetector$OnShoveGestureListener0) {
    }

    @Override  // com.dji.industry.pandora.uikit.gesture.BaseGestureDetector
    protected void HN() {
    }

    public float Rn() {
    }

    @Override  // com.dji.industry.pandora.uikit.gesture.TwoFingerGestureDetector
    protected boolean Wwwwwwwwwwwwww(MotionEvent motionEvent0) {
    }

    @Override  // com.dji.industry.pandora.uikit.gesture.TwoFingerGestureDetector
    protected void Wwwwwwwwwwwwwwww(MotionEvent motionEvent0) {
    }

    @Override  // com.dji.industry.pandora.uikit.gesture.TwoFingerGestureDetector
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, MotionEvent motionEvent0) {
        switch(v) {
            case 2: {
                this.Wwwwwwwwwwwwwwww(motionEvent0);
                if(((this.cgN / this.cgO > 0.5f)) && ((Math.abs(this.Rn()) > 0.5f)) && (this.chc.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this))) {
                    this.cgL.recycle();
                    this.cgL = MotionEvent.obtain(motionEvent0);
                }
                return;
            }
            case 3: {
                if(!this.cgZ) {
                    this.chc.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
                }
                this.HN();
                return;
            }
            case 6: {
                break;
            }
            default: {
                return;
            }
        }
        this.Wwwwwwwwwwwwwwww(motionEvent0);
        if(!this.cgZ) {
            this.chc.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        }
        this.HN();
    }

    @Override  // com.dji.industry.pandora.uikit.gesture.TwoFingerGestureDetector
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, MotionEvent motionEvent0) {
        switch(v) {
            case 2: {
                if(this.cgZ) {
                    this.cgZ = this.Wwwwwwwwwwwwww(motionEvent0);
                    if(!this.cgZ) {
                        this.cgK = this.chc.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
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
                    this.cgK = this.chc.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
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

