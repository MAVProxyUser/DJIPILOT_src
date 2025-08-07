package com.dji.industry.pilot.playback.pano.util;

import android.content.res.Resources;
import android.opengl.GLSurfaceView;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector.SimpleOnScaleGestureListener;
import android.view.ScaleGestureDetector;
import com.dji.industry.pilot.playback.pano.object.OnSpherePanoramaViewClickListener;
import com.dji.industry.pilot.playback.pano.object.PanoramaViewerMode;
import com.dji.industry.pilot.playback.pano.render.SpherePanoramaRender;

public class SpherePanoramaTouchHelper {
    private float coD;
    private GestureDetector dDe;
    private static final float gbk;
    private static final float gbl;
    private GLSurfaceView gbm;
    private ScaleGestureDetector gbo;
    private float gbq;
    private SpherePanoramaRender ggq;
    private OnSpherePanoramaViewClickListener ggr;

    static {
        SpherePanoramaTouchHelper.gbk = Resources.getSystem().getDisplayMetrics().density;
    }

    public boolean Kkkkkkkkkkkkkkkkkkkkk(MotionEvent motionEvent0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpherePanoramaTouchHelper spherePanoramaTouchHelper0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpherePanoramaTouchHelper spherePanoramaTouchHelper0) {
    }

    static OnSpherePanoramaViewClickListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpherePanoramaTouchHelper spherePanoramaTouchHelper0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpherePanoramaTouchHelper spherePanoramaTouchHelper0, float f) {
        spherePanoramaTouchHelper0.coD = f;
        return f;
    }

    static SpherePanoramaRender Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpherePanoramaTouchHelper spherePanoramaTouchHelper0) {
        return spherePanoramaTouchHelper0.ggq;
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpherePanoramaTouchHelper spherePanoramaTouchHelper0, float f) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpherePanoramaTouchHelper spherePanoramaTouchHelper0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GLSurfaceView gLSurfaceView0, SpherePanoramaRender spherePanoramaRender0) {
        this.gbm = gLSurfaceView0;
        this.ggq = spherePanoramaRender0;
        this.dDe = new GestureDetector(gLSurfaceView0.getContext(), new GestureDetector.SimpleOnGestureListener() {
            final SpherePanoramaTouchHelper ggs;

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onDoubleTap(MotionEvent motionEvent0) {
                this.ggs.bxF();
                return true;
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onScroll(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent0) {
                if(SpherePanoramaTouchHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ggs)) {
                    if(SpherePanoramaTouchHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ggs).getViewerMode() == PanoramaViewerMode.OUTSIDE) {
                        SpherePanoramaTouchHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ggs).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaViewerMode.INSIDE, true);
                        return true;
                    }
                    if(SpherePanoramaTouchHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ggs) != null) {
                        SpherePanoramaTouchHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ggs).onClick();
                    }
                    return true;
                }
                return false;
            }
        });
        this.gbo = new ScaleGestureDetector(gLSurfaceView0.getContext(), new ScaleGestureDetector.SimpleOnScaleGestureListener() {
            final SpherePanoramaTouchHelper ggs;

            @Override  // android.view.ScaleGestureDetector$SimpleOnScaleGestureListener
            public boolean onScale(ScaleGestureDetector scaleGestureDetector0) {
            }
        });
        this.bxF();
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
    }
}

