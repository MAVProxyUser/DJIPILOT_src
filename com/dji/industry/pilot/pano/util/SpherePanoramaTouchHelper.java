package com.dji.industry.pilot.pano.util;

import android.content.res.Resources;
import android.opengl.GLSurfaceView;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector.SimpleOnScaleGestureListener;
import android.view.ScaleGestureDetector;
import com.dji.industry.pilot.pano.object.OnSpherePanoramaViewClickListener;
import com.dji.industry.pilot.pano.render.SpherePanoramaRender;

public class SpherePanoramaTouchHelper {
    private float coD;
    private GestureDetector dDe;
    private static final float gbk;
    private static final float gbl;
    private GLSurfaceView gbm;
    private SpherePanoramaRender gbn;
    private ScaleGestureDetector gbo;
    private OnSpherePanoramaViewClickListener gbp;
    private float gbq;

    static {
        SpherePanoramaTouchHelper.gbk = Resources.getSystem().getDisplayMetrics().density;
    }

    public boolean Kkkkkkkkkkkkkkkkkkkkk(MotionEvent motionEvent0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpherePanoramaTouchHelper spherePanoramaTouchHelper0) {
        return spherePanoramaTouchHelper0.coD;
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpherePanoramaTouchHelper spherePanoramaTouchHelper0) {
    }

    static OnSpherePanoramaViewClickListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpherePanoramaTouchHelper spherePanoramaTouchHelper0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpherePanoramaTouchHelper spherePanoramaTouchHelper0, float f) {
    }

    static SpherePanoramaRender Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpherePanoramaTouchHelper spherePanoramaTouchHelper0) {
        return spherePanoramaTouchHelper0.gbn;
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpherePanoramaTouchHelper spherePanoramaTouchHelper0, float f) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpherePanoramaTouchHelper spherePanoramaTouchHelper0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GLSurfaceView gLSurfaceView0, SpherePanoramaRender spherePanoramaRender0) {

        class com.dji.industry.pilot.pano.util.SpherePanoramaTouchHelper.1 extends GestureDetector.SimpleOnGestureListener {
            final SpherePanoramaTouchHelper gbr;

            com.dji.industry.pilot.pano.util.SpherePanoramaTouchHelper.1(SpherePanoramaTouchHelper spherePanoramaTouchHelper0) {
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onDoubleTap(MotionEvent motionEvent0) {
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onScroll(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent0) {
            }
        }


        class com.dji.industry.pilot.pano.util.SpherePanoramaTouchHelper.2 extends ScaleGestureDetector.SimpleOnScaleGestureListener {
            final SpherePanoramaTouchHelper gbr;

            com.dji.industry.pilot.pano.util.SpherePanoramaTouchHelper.2(SpherePanoramaTouchHelper spherePanoramaTouchHelper0) {
            }

            @Override  // android.view.ScaleGestureDetector$SimpleOnScaleGestureListener
            public boolean onScale(ScaleGestureDetector scaleGestureDetector0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnSpherePanoramaViewClickListener onSpherePanoramaViewClickListener0) {
    }

    public void bxF() {
    }

    private boolean bxG() {
    }

    static float bxH() {
        return SpherePanoramaTouchHelper.gbk;
    }

    public void destroy() {
        this.dDe = null;
        this.gbo = null;
        this.gbm = null;
        this.gbn = null;
        this.gbp = null;
    }
}

