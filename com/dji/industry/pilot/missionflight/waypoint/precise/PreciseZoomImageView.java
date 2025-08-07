package com.dji.industry.pilot.missionflight.waypoint.precise;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector.SimpleOnScaleGestureListener;
import android.view.ScaleGestureDetector;
import com.yalantis.ucrop.view.CropImageView;

public class PreciseZoomImageView extends CropImageView {
    class GestureListener extends GestureDetector.SimpleOnGestureListener {
        final PreciseZoomImageView fSL;

        private GestureListener() {
        }

        GestureListener(PreciseZoomImageView preciseZoomImageView0, com.dji.industry.pilot.missionflight.waypoint.precise.PreciseZoomImageView.1 preciseZoomImageView$10) {
        }

        @Override  // android.view.GestureDetector$SimpleOnGestureListener
        public boolean onScroll(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
        }
    }

    class ScaleListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        final PreciseZoomImageView fSL;

        private ScaleListener(PreciseZoomImageView preciseZoomImageView0) {
        }

        ScaleListener(com.dji.industry.pilot.missionflight.waypoint.precise.PreciseZoomImageView.1 preciseZoomImageView$10) {
        }

        @Override  // android.view.ScaleGestureDetector$SimpleOnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector0) {
        }
    }

    private GestureDetector dDe;
    private ScaleGestureDetector fSG;
    private float fSH;
    private float fSI;
    private PreciseImageZoomListener fSJ;
    private float fSK;

    public PreciseZoomImageView(Context context0) {
    }

    public PreciseZoomImageView(Context context0, AttributeSet attributeSet0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreciseZoomImageView preciseZoomImageView0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreciseZoomImageView preciseZoomImageView0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreciseZoomImageView preciseZoomImageView0) {
    }

    private void btO() {
        this.dDe = new GestureDetector(this.getContext(), new GestureListener(this, null), null, true);
        this.fSG = new ScaleGestureDetector(this.getContext(), new ScaleListener(this, null));
    }

    @Override  // com.yalantis.ucrop.view.TransformImageView
    public void init() {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        if((motionEvent0.getAction() & 0xFF) == 0) {
            this.cqP();
        }
        if(motionEvent0.getPointerCount() > 1) {
            this.fSH = (motionEvent0.getX(0) + motionEvent0.getX(1)) / 2.0f;
            this.fSI = (motionEvent0.getY(0) + motionEvent0.getY(1)) / 2.0f;
        }
        this.dDe.onTouchEvent(motionEvent0);
        this.fSG.onTouchEvent(motionEvent0);
        if((motionEvent0.getAction() & 0xFF) == 1) {
            this.cMh();
        }
        return true;
    }

    @Override  // android.widget.ImageView
    public void setImageDrawable(Drawable drawable0) {
    }

    @Override  // com.yalantis.ucrop.view.TransformImageView
    public void setImageMatrix(Matrix matrix0) {
    }

    public void setOnZoomListener(PreciseImageZoomListener preciseImageZoomListener0) {
    }

    class com.dji.industry.pilot.missionflight.waypoint.precise.PreciseZoomImageView.1 {
    }

}

