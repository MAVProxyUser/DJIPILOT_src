package com.dji.industry.pilot.playback.pano.render;

import android.graphics.Bitmap;
import android.opengl.GLSurfaceView.Renderer;
import com.dji.industry.pilot.playback.pano.filter.SpherePanoramaFilter;
import com.dji.industry.pilot.playback.pano.object.OnViewerModeChangeListener;
import com.dji.industry.pilot.playback.pano.object.PanoramaViewerMode;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public class SpherePanoramaRender implements GLSurfaceView.Renderer, OnViewerModeChangeListener {
    public interface OnRenderListener {
        void bxz();
    }

    private boolean gaV;
    private int gat;
    private int gau;
    private OnViewerModeChangeListener ggl;
    private SpherePanoramaFilter ggo;
    private OnRenderListener ggp;

    public void Kkkkkkkkkkkkkkkkkk(Bitmap bitmap0) {
        this.ggo = new SpherePanoramaFilter(bitmap0);
    }

    public void N(float f) {
    }

    public void O(float f) {
    }

    public void P(float f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaViewerMode panoramaViewerMode0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnRenderListener spherePanoramaRender$OnRenderListener0) {
    }

    public float bxw() {
    }

    public float bxx() {
    }

    public void destroy() {
    }

    public PanoramaViewerMode getViewerMode() {
    }

    @Override  // android.opengl.GLSurfaceView$Renderer
    public void onDrawFrame(GL10 gL100) {
    }

    @Override  // android.opengl.GLSurfaceView$Renderer
    public void onSurfaceChanged(GL10 gL100, int v, int v1) {
        this.gat = v;
        this.gau = v1;
        SpherePanoramaFilter spherePanoramaFilter0 = this.ggo;
        if(spherePanoramaFilter0 != null && (this.gaV)) {
            spherePanoramaFilter0.ad(v, v1);
        }
    }

    @Override  // android.opengl.GLSurfaceView$Renderer
    public void onSurfaceCreated(GL10 gL100, EGLConfig eGLConfig0) {
    }

    @Override  // com.dji.industry.pilot.playback.pano.object.OnViewerModeChangeListener
    public void onViewerModeChanged(PanoramaViewerMode panoramaViewerMode0) {
    }

    public void setViewerModeChangeListener(OnViewerModeChangeListener onViewerModeChangeListener0) {
    }
}

