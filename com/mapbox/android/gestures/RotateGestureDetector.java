package com.mapbox.android.gestures;

import android.content.Context;
import java.util.Set;

public class RotateGestureDetector extends ProgressiveGesture {
    public interface OnRotateGestureListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RotateGestureDetector arg1, float arg2, float arg3, float arg4);

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RotateGestureDetector arg1);

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RotateGestureDetector arg1, float arg2, float arg3);
    }

    public static class SimpleOnRotateGestureListener implements OnRotateGestureListener {
        @Override  // com.mapbox.android.gestures.RotateGestureDetector$OnRotateGestureListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RotateGestureDetector rotateGestureDetector0, float f, float f1, float f2) {
        }

        @Override  // com.mapbox.android.gestures.RotateGestureDetector$OnRotateGestureListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RotateGestureDetector rotateGestureDetector0) {
            return true;
        }

        @Override  // com.mapbox.android.gestures.RotateGestureDetector$OnRotateGestureListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RotateGestureDetector rotateGestureDetector0, float f, float f1) {
            return true;
        }
    }

    private static final Set hWT;
    float hXA;
    private float hXy;
    float hXz;

    static {
    }

    public RotateGestureDetector(Context context0, AndroidGesturesManager androidGesturesManager0) {
    }

    @Override  // com.mapbox.android.gestures.MultiFingerGesture
    protected boolean Av(int v) {
    }

    float Illlllllllllllllll(float f, float f1) {
    }

    public void aN(float f) {
    }

    float coL() {
    }

    public float coM() {
    }

    public float coN() {
        return this.hXA;
    }

    public float coO() {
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
    }
}

