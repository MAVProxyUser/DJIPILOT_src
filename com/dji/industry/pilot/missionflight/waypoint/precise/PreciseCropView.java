package com.dji.industry.pilot.missionflight.waypoint.precise;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.FrameLayout;

public class PreciseCropView extends FrameLayout {
    private GestureDetector dDe;
    private static final int fRA;
    public static final int fRB;
    private int fRC;
    private int fRD;
    private RectF fRE;
    private RectF fRF;
    private RectF fRG;
    private RectF fRH;
    private Paint fRI;
    private Paint fRJ;
    private Matrix fRK;
    private Bitmap fRL;
    private Bitmap fRM;
    private Bitmap fRN;
    private float fRO;
    private boolean fRP;
    private Matrix fRQ;
    private Path fRR;
    private PreciseImageCropListener fRS;
    private GestureDetector.SimpleOnGestureListener fRT;
    private Matrix mMatrix;

    public PreciseCropView(Context context0) {
    }

    public PreciseCropView(Context context0, AttributeSet attributeSet0) {
    }

    private void Illlllllllllllllllllllllllll(float f, float f1) {
    }

    private void Illllllllllllllllllllllllllll(float f, float f1) {
    }

    private void Kk(float f, float f1) {
    }

    private void Kkk(float f, float f1) {
    }

    private void Kkkk(float f, float f1) {
    }

    private void Wwwwwwww(Canvas canvas0) {
    }

    static RectF Wwwwwwwwwwwwwwwwwwwwwwwwwww(PreciseCropView preciseCropView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(PreciseCropView preciseCropView0) {
    }

    static Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreciseCropView preciseCropView0) {
    }

    static Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreciseCropView preciseCropView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreciseCropView preciseCropView0, float f, float f1) {
        preciseCropView0.Illlllllllllllllllllllllllll(f, f1);
    }

    static Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreciseCropView preciseCropView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreciseCropView preciseCropView0, float f, float f1) {
    }

    static RectF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreciseCropView preciseCropView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreciseCropView preciseCropView0, float f, float f1) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreciseCropView preciseCropView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, RectF rectF0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreciseCropView preciseCropView0, float f, float f1) {
        preciseCropView0.Kkk(f, f1);
    }

    static Matrix Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreciseCropView preciseCropView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, RectF rectF0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreciseCropView preciseCropView0, float f, float f1) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3, float f4) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreciseCropView preciseCropView0, float f, float f1, float f2, float f3, float f4) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreciseCropView preciseCropView0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, RectF rectF1, float f) {
        if(rectF1 == null) {
            this.fRF.setEmpty();
        }
        else {
            this.fRF.set(rectF1);
        }
        if(rectF0 == null) {
            this.fRE.setEmpty();
        }
        else {
            this.fRE.set(rectF0);
        }
        if(this.fRF.isEmpty()) {
            this.fRH.setEmpty();
        }
        else {
            this.mMatrix.mapRect(this.fRH, this.fRF);
        }
        if(this.fRE.isEmpty()) {
            this.fRG.setEmpty();
        }
        else {
            this.mMatrix.mapRect(this.fRG, this.fRE);
            this.fRC = (int)(this.fRG.width() / 5.0f);
        }
        this.fRO = f;
        this.postInvalidate();
    }

    private void btG() {
        this.fRH.set(0.0f, 0.0f, 0.0f, 0.0f);
        this.fRK.mapRect(this.fRF, this.fRH);
        this.fRO = 0.0f;
        this.invalidate();
        PreciseImageCropListener preciseImageCropListener0 = this.fRS;
        if(preciseImageCropListener0 != null) {
            preciseImageCropListener0.onCropChange(this.getCropPosition(), 0.0f);
        }
    }

    private void btH() {
        if((this.fRH.left < this.fRG.left)) {
            this.fRH.left = this.fRG.left;
        }
        if((this.fRH.top < this.fRG.top)) {
            this.fRH.top = this.fRG.top;
        }
        if((this.fRH.right > this.fRG.right)) {
            this.fRH.right = this.fRG.right;
        }
        if((this.fRH.bottom > this.fRG.bottom)) {
            this.fRH.bottom = this.fRG.bottom;
        }
    }

    private void btI() {
    }

    @Override  // android.view.ViewGroup
    protected void dispatchDraw(Canvas canvas0) {
        super.dispatchDraw(canvas0);
        if(!this.fRH.isEmpty()) {
            canvas0.save();
            canvas0.rotate(this.fRO, this.fRH.centerX(), this.fRH.centerY());
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0, this.fRH);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(canvas0, this.fRH);
            this.Wwwwwwww(canvas0);
            canvas0.restore();
        }
    }

    public RectF getCropPosition() {
    }

    private void init() {
    }

    @Override  // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        switch(motionEvent0.getActionMasked()) {
            case 1: 
            case 3: {
                this.fRP = false;
                this.invalidate();
                return this.dDe.onTouchEvent(motionEvent0);
            }
            default: {
                return this.dDe.onTouchEvent(motionEvent0);
            }
        }
    }

    public void setCropMatrix(Matrix matrix0) {
        if(matrix0 == null) {
            this.mMatrix.reset();
        }
        else {
            this.mMatrix.set(matrix0);
        }
        this.mMatrix.invert(this.fRK);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fRE, this.fRF, this.fRO);
    }

    public void setOnCropChangeListener(PreciseImageCropListener preciseImageCropListener0) {
    }

    class com.dji.industry.pilot.missionflight.waypoint.precise.PreciseCropView.1 extends GestureDetector.SimpleOnGestureListener {
        final int fRU;
        final int fRV;
        final int fRW;
        final int fRX;
        final int fRY;
        final int fRZ;
        int fSa;
        final PreciseCropView fSb;

        com.dji.industry.pilot.missionflight.waypoint.precise.PreciseCropView.1(PreciseCropView preciseCropView0) {
        }

        @Override  // android.view.GestureDetector$SimpleOnGestureListener
        public boolean onDown(MotionEvent motionEvent0) {
        }

        @Override  // android.view.GestureDetector$SimpleOnGestureListener
        public boolean onScroll(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
        }

        @Override  // android.view.GestureDetector$SimpleOnGestureListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent0) {
        }
    }

}

