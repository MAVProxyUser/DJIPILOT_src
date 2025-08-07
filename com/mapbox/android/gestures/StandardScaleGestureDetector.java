package com.mapbox.android.gestures;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.MotionEvent;
import androidx.core.view.GestureDetectorCompat;
import java.util.Set;

public class StandardScaleGestureDetector extends ProgressiveGesture {
    public static class SimpleStandardOnScaleGestureListener implements StandardOnScaleGestureListener {
        @Override  // com.mapbox.android.gestures.StandardScaleGestureDetector$StandardOnScaleGestureListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StandardScaleGestureDetector standardScaleGestureDetector0) {
        }

        @Override  // com.mapbox.android.gestures.StandardScaleGestureDetector$StandardOnScaleGestureListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StandardScaleGestureDetector standardScaleGestureDetector0, float f, float f1) {
        }

        @Override  // com.mapbox.android.gestures.StandardScaleGestureDetector$StandardOnScaleGestureListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StandardScaleGestureDetector standardScaleGestureDetector0) {
        }
    }

    public interface StandardOnScaleGestureListener {
        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StandardScaleGestureDetector arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StandardScaleGestureDetector arg1, float arg2, float arg3);

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StandardScaleGestureDetector arg1);
    }

    private static final Set hWT;
    private static final float hXH;
    private final GestureDetectorCompat hXI;
    private boolean hXJ;
    private PointF hXK;
    private float hXL;
    private float hXM;
    private float hXN;
    private float hXO;
    private float hXP;
    private float hXQ;
    private float hXR;
    private float hXS;
    private float hXT;
    private float hXU;
    private float hXV;
    private boolean hXW;
    private float hXX;

    static {
    }

    public StandardScaleGestureDetector(Context context0, AndroidGesturesManager androidGesturesManager0) {

        class com.mapbox.android.gestures.StandardScaleGestureDetector.1 extends GestureDetector.SimpleOnGestureListener {
            final StandardScaleGestureDetector hXY;

            com.mapbox.android.gestures.StandardScaleGestureDetector.1(StandardScaleGestureDetector standardScaleGestureDetector0) {
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onDoubleTapEvent(MotionEvent motionEvent0) {
            }
        }

    }

    public void AB(int v) {
    }

    @Override  // com.mapbox.android.gestures.ProgressiveGesture
    protected boolean Kkkkkkkkkkkkkkkkkkk(MotionEvent motionEvent0) {
    }

    static PointF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StandardScaleGestureDetector standardScaleGestureDetector0, PointF pointF0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StandardScaleGestureDetector standardScaleGestureDetector0, boolean z) {
    }

    public void aQ(float f) {
    }

    @Override  // com.mapbox.android.gestures.MultiFingerGesture
    protected boolean coC() {
    }

    public boolean coV() {
    }

    public float coW() {
    }

    public float coX() {
        return this.hXL;
    }

    public float coY() {
    }

    public float coZ() {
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
    protected int coo() {
    }

    private float cpa() {
    }

    public float getCurrentSpan() {
    }

    public float getCurrentSpanX() {
    }

    public float getCurrentSpanY() {
        return this.hXQ;
    }

    public float getPreviousSpan() {
        return this.hXR;
    }

    public float getPreviousSpanX() {
    }

    public float getPreviousSpanY() {
    }

    public float getScaleFactor() {
    }

    @Override  // com.mapbox.android.gestures.MultiFingerGesture
    protected void reset() {
    }
}

