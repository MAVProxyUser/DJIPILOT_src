package com.mapbox.android.gestures;

import android.content.Context;
import java.util.Set;

public class SidewaysShoveGestureDetector extends ProgressiveGesture {
    public interface OnSidewaysShoveGestureListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SidewaysShoveGestureDetector arg1, float arg2, float arg3);

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SidewaysShoveGestureDetector arg1);

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SidewaysShoveGestureDetector arg1, float arg2, float arg3);
    }

    public static class SimpleOnSidewaysShoveGestureListener implements OnSidewaysShoveGestureListener {
        @Override  // com.mapbox.android.gestures.SidewaysShoveGestureDetector$OnSidewaysShoveGestureListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SidewaysShoveGestureDetector sidewaysShoveGestureDetector0, float f, float f1) {
        }

        @Override  // com.mapbox.android.gestures.SidewaysShoveGestureDetector$OnSidewaysShoveGestureListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SidewaysShoveGestureDetector sidewaysShoveGestureDetector0) {
        }

        @Override  // com.mapbox.android.gestures.SidewaysShoveGestureDetector$OnSidewaysShoveGestureListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SidewaysShoveGestureDetector sidewaysShoveGestureDetector0, float f, float f1) {
        }
    }

    private static final Set hWT;
    private float hXB;
    private float hXC;
    float hXD;
    float hXE;

    static {
    }

    public SidewaysShoveGestureDetector(Context context0, AndroidGesturesManager androidGesturesManager0) {
        super(context0, androidGesturesManager0);
    }

    public void AA(int v) {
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
        float f = (this.coc().getX(this.coc().findPointerIndex(((Integer)this.hXl.get(0)).intValue())) + this.coc().getX(this.coc().findPointerIndex(((Integer)this.hXl.get(1)).intValue()))) / 2.0f;
        return (this.Rs().getX(this.Rs().findPointerIndex(((Integer)this.hXl.get(0)).intValue())) + this.Rs().getX(this.Rs().findPointerIndex(((Integer)this.hXl.get(1)).intValue()))) / 2.0f - f;
    }

    public float coR() {
    }

    public float coS() {
    }

    public float coT() {
    }

    public float coU() {
    }

    @Override  // com.mapbox.android.gestures.ProgressiveGesture
    protected Set coj() {
    }

    @Override  // com.mapbox.android.gestures.MultiFingerGesture
    protected boolean cok() {
    }

    @Override  // com.mapbox.android.gestures.ProgressiveGesture
    protected void con() {
    }

    @Override  // com.mapbox.android.gestures.MultiFingerGesture
    protected void reset() {
        super.reset();
        this.hXD = 0.0f;
    }
}

