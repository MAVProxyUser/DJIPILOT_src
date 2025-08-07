package com.dji.industry.pilot.playback.pano.filter;

import android.opengl.GLES30;
import android.opengl.Matrix;
import com.dji.industry.pilot.playback.pano.object.OnViewerModeChangeListener;
import com.dji.industry.pilot.playback.pano.object.PanoramaViewerMode;
import com.dji.industry.pilot.playback.pano.object.Sphere;
import com.dji.industry.pilot.playback.pano.shader.PassThroughGLShader;
import com.dji.industry.pilot.playback.pano.util.GLUtils;
import io.reactivex.disposables.CompositeDisposable;

public class SphereFilter extends AbstractFilter {
    private float ehh;
    private float ehi;
    private final float[] gaD;
    private static final int gaE;
    private static final float gaF;
    private final float[] gaI;
    private final float[] gaJ;
    private final float[] gaK;
    private final float[] gaL;
    private final PassThroughGLShader ggi;
    private final Sphere ggj;
    private PanoramaViewerMode ggk;
    private OnViewerModeChangeListener ggl;
    private final CompositeDisposable mCompositeDisposable;
    private float mRatio;
    private float mScale;

    private void Illllllllll(Long long0) throws Exception {
    }

    private void Illlllllllll(Long long0) throws Exception {
    }

    public void N(float f) {
    }

    public void O(float f) {
    }

    public void P(float f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaViewerMode panoramaViewerMode0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.playback.pano.filter.AbstractFilter
    public void ad(int v, int v1) {
    }

    private void bxu() {
    }

    private void bxv() {
    }

    public float bxw() {
    }

    public float bxx() {
    }

    @Override  // com.dji.industry.pilot.playback.pano.filter.AbstractFilter
    public void destroy() {
    }

    public PanoramaViewerMode getViewerMode() {
    }

    @Override  // com.dji.industry.pilot.playback.pano.filter.AbstractFilter
    public void initialize() {
    }

    public static void lambda$QW2d-oag7z4PygqGtARvQJ-T9J0(SphereFilter sphereFilter0, Long long0) {
    }

    public static void lambda$q5pWEp4zqUlZFdbOYias80hYPgs(SphereFilter sphereFilter0, Long long0) {
    }

    public void setViewerModeChangeListener(OnViewerModeChangeListener onViewerModeChangeListener0) {
    }

    @Override  // com.dji.industry.pilot.playback.pano.filter.AbstractFilter
    public void uF(int v) {
        this.ggi.bxA();
        int v1 = this.ggi.bxB();
        this.ggj.uG(v1);
        int v2 = this.ggi.bxC();
        this.ggj.uH(v2);
        Matrix.perspectiveM(this.gaD, 0, ((float)(Math.toDegrees(Math.atan(this.mScale)) * 3.0)), this.mRatio, 1.0f, 500.0f);
        if(this.ggk == PanoramaViewerMode.INSIDE) {
            float f = this.ehi;
            if((f > 90.0f)) {
                f = 90.0f;
            }
            else if((f < -90.0f)) {
                f = -90.0f;
            }
            this.ehi = f;
            Matrix.setIdentityM(this.gaI, 0);
            Matrix.rotateM(this.gaI, 0, this.ehi, 1.0f, 0.0f, 0.0f);
            Matrix.rotateM(this.gaI, 0, this.ehh, 0.0f, 1.0f, 0.0f);
        }
        else {
            Matrix.setIdentityM(this.gaI, 0);
        }
        Matrix.multiplyMM(this.gaK, 0, this.gaJ, 0, this.gaI, 0);
        Matrix.multiplyMM(this.gaL, 0, this.gaD, 0, this.gaK, 0);
        GLES30.glUniformMatrix4fv(this.ggi.bxE(), 1, false, this.gaL, 0);
        GLUtils.kE("glUniformMatrix4fv");
        this.ggj.bxy();
    }
}

