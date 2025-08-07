package com.dji.industry.pilot.pano.render;

import android.graphics.Bitmap;
import android.opengl.GLSurfaceView.Renderer;
import com.dji.industry.pilot.pano.filter.SpherePanoramaFilter;
import com.dji.industry.pilot.pano.object.OnViewerModeChangeListener;
import com.dji.industry.pilot.pano.object.PanoramaViewerMode;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public class SpherePanoramaRender implements GLSurfaceView.Renderer, OnViewerModeChangeListener {
    public interface OnRenderListener {
        void bxz();
    }

    private OnViewerModeChangeListener gaM;
    private SpherePanoramaFilter gaU;
    private boolean gaV;
    private OnRenderListener gaW;
    private int gat;
    private int gau;

    public void Kkkkkkkkkkkkkkkkkk(Bitmap bitmap0) {
    }

    public void N(float f) {
    }

    public void O(float f) {
    }

    public void P(float f) {
        SpherePanoramaFilter spherePanoramaFilter0 = this.gaU;
        if(spherePanoramaFilter0 != null) {
            spherePanoramaFilter0.P(f);
        }
    }

    @Override  // com.dji.industry.pilot.pano.object.OnViewerModeChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaViewerMode panoramaViewerMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaViewerMode panoramaViewerMode0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnRenderListener spherePanoramaRender$OnRenderListener0) {
    }

    public float bxw() {
        return this.gaU == null ? 0.0f : this.gaU.bxw();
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
    }

    @Override  // android.opengl.GLSurfaceView$Renderer
    public void onSurfaceCreated(GL10 gL100, EGLConfig eGLConfig0) {
    }

    public void setViewerModeChangeListener(OnViewerModeChangeListener onViewerModeChangeListener0) {
    }
}

