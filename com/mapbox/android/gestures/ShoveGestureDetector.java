package com.mapbox.android.gestures;

import android.content.Context;
import java.util.Set;

public class ShoveGestureDetector extends ProgressiveGesture {
    public interface OnShoveGestureListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShoveGestureDetector arg1, float arg2, float arg3);

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShoveGestureDetector arg1);

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShoveGestureDetector arg1, float arg2, float arg3);
    }

    public static class SimpleOnShoveGestureListener implements OnShoveGestureListener {
        @Override  // com.mapbox.android.gestures.ShoveGestureDetector$OnShoveGestureListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShoveGestureDetector shoveGestureDetector0, float f, float f1) {
        }

        @Override  // com.mapbox.android.gestures.ShoveGestureDetector$OnShoveGestureListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShoveGestureDetector shoveGestureDetector0) {
        }

        @Override  // com.mapbox.android.gestures.ShoveGestureDetector$OnShoveGestureListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShoveGestureDetector shoveGestureDetector0, float f, float f1) {
        }
    }

    private static final Set hWT;
    private float hXB;
    private float hXC;
    float hXD;
    float hXE;

    static {
    }

    public ShoveGestureDetector(Context context0, AndroidGesturesManager androidGesturesManager0) {
    }

    public void AA(int v) {
        this.aO(this.context.getResources().getDimension(v));
    }

    @Override  // com.mapbox.android.gestures.MultiFingerGesture
    protected boolean Av(int v) {
    }

    public void aO(float f) {
    }

    public void aP(float f) {
    }

    @Override  // com.mapbox.android.gestures.MultiFingerGesture
    protected boolean coC() {
    }

    boolean coP() {
    }

    float coQ() {
    }

    public float coR() {
    }

    public float coS() {
        return this.hXE;
    }

    public float coT() {
        return this.hXC;
    }

    public float coU() {
    }

    @Override  // com.mapbox.android.gestures.ProgressiveGesture
    protected Set coj() {
    }

    @Override  // com.mapbox.android.gestures.MultiFingerGesture
    protected boolean cok() {
        super.cok();
        this.hXE = this.coQ();
        this.hXD += this.hXE;
        if((this.isInProgress()) && this.hXE != 0.0f) {
            return ((OnShoveGestureListener)this.hWC).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.hXE, this.hXD);
        }
        if((this.Av(3)) && (((OnShoveGestureListener)this.hWC).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this))) {
            this.coJ();
            return true;
        }
        return false;
    }

    @Override  // com.mapbox.android.gestures.ProgressiveGesture
    protected void con() {
    }

    @Override  // com.mapbox.android.gestures.MultiFingerGesture
    protected void reset() {
    }
}

