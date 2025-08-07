package com.yalantis.ucrop.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector.SimpleOnScaleGestureListener;
import android.view.ScaleGestureDetector;
import com.yalantis.ucrop.util.RotationGestureDetector.SimpleOnRotationGestureListener;
import com.yalantis.ucrop.util.RotationGestureDetector;

public class GestureCropImageView extends CropImageView {
    class GestureListener extends GestureDetector.SimpleOnGestureListener {
        final GestureCropImageView iPt;

        private GestureListener(GestureCropImageView gestureCropImageView0) {
        }

        GestureListener(GestureCropImageView gestureCropImageView0, com.yalantis.ucrop.view.GestureCropImageView.1 gestureCropImageView$10) {
        }

        @Override  // android.view.GestureDetector$SimpleOnGestureListener
        public boolean onDoubleTap(MotionEvent motionEvent0) {
            float f = this.iPt.getDoubleTapTargetScale();
            float f1 = motionEvent0.getX();
            float f2 = motionEvent0.getY();
            this.iPt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, f1, f2, 200L);
            return super.onDoubleTap(motionEvent0);
        }

        @Override  // android.view.GestureDetector$SimpleOnGestureListener
        public boolean onScroll(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
        }
    }

    class RotateListener extends SimpleOnRotationGestureListener {
        final GestureCropImageView iPt;

        private RotateListener(GestureCropImageView gestureCropImageView0) {
        }

        RotateListener(com.yalantis.ucrop.view.GestureCropImageView.1 gestureCropImageView$10) {
        }

        @Override  // com.yalantis.ucrop.util.RotationGestureDetector$SimpleOnRotationGestureListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RotationGestureDetector rotationGestureDetector0) {
            float f = rotationGestureDetector0.getAngle();
            this.iPt.Wwwwwwwwwwwwwwwwwwwwwww(f, GestureCropImageView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iPt), GestureCropImageView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iPt));
            return true;
        }
    }

    class ScaleListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        final GestureCropImageView iPt;

        private ScaleListener(GestureCropImageView gestureCropImageView0) {
        }

        ScaleListener(GestureCropImageView gestureCropImageView0, com.yalantis.ucrop.view.GestureCropImageView.1 gestureCropImageView$10) {
        }

        @Override  // android.view.ScaleGestureDetector$SimpleOnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector0) {
            float f = scaleGestureDetector0.getScaleFactor();
            float f1 = GestureCropImageView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iPt);
            float f2 = GestureCropImageView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iPt);
            this.iPt.Wwwwwwwwwwwwwwwwwwwwwwww(f, f1, f2);
            return true;
        }
    }

    private GestureDetector dDe;
    private ScaleGestureDetector fSG;
    private float fSH;
    private float fSI;
    private static final int iPo;
    private RotationGestureDetector iPp;
    private boolean iPq;
    private boolean iPr;
    private int iPs;

    public GestureCropImageView(Context context0) {
    }

    public GestureCropImageView(Context context0, AttributeSet attributeSet0) {
    }

    public GestureCropImageView(Context context0, AttributeSet attributeSet0, int v) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GestureCropImageView gestureCropImageView0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GestureCropImageView gestureCropImageView0) {
    }

    private void btO() {
        this.dDe = new GestureDetector(this.getContext(), new GestureListener(this, null), null, true);
        this.fSG = new ScaleGestureDetector(this.getContext(), new ScaleListener(this, null));
        this.iPp = new RotationGestureDetector(new RotateListener(this, null));
    }

    public boolean cMm() {
    }

    public boolean cMn() {
    }

    public int getDoubleTapScaleSteps() {
    }

    protected float getDoubleTapTargetScale() {
    }

    @Override  // com.yalantis.ucrop.view.TransformImageView
    protected void init() {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    public void setDoubleTapScaleSteps(int v) {
    }

    public void setRotateEnabled(boolean z) {
    }

    public void setScaleEnabled(boolean z) {
    }

    class com.yalantis.ucrop.view.GestureCropImageView.1 {
    }

}

