package com.dji.industry.pilot.pano.filter;

import com.dji.industry.pilot.pano.object.OnViewerModeChangeListener;
import com.dji.industry.pilot.pano.object.PanoramaViewerMode;
import com.dji.industry.pilot.pano.object.Sphere;
import com.dji.industry.pilot.pano.shader.PassThroughGLShader;
import io.reactivex.disposables.CompositeDisposable;

public class SphereFilter extends AbstractFilter {
    private float ehh;
    private float ehi;
    private final PassThroughGLShader gaC;
    private final float[] gaD;
    private static final int gaE;
    private static final float gaF;
    private final Sphere gaG;
    private PanoramaViewerMode gaH;
    private final float[] gaI;
    private final float[] gaJ;
    private final float[] gaK;
    private final float[] gaL;
    private OnViewerModeChangeListener gaM;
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
        this.ehh = f;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaViewerMode panoramaViewerMode0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.pano.filter.AbstractFilter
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

    @Override  // com.dji.industry.pilot.pano.filter.AbstractFilter
    public void destroy() {
    }

    public PanoramaViewerMode getViewerMode() {
    }

    @Override  // com.dji.industry.pilot.pano.filter.AbstractFilter
    public void initialize() {
        this.gaC.create();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanoramaViewerMode.OUTSIDE, false);
    }

    public static void lambda$-i4TqWGSKVwJPOBpRNntDgdhy1Q(SphereFilter sphereFilter0, Long long0) {
    }

    public static void lambda$vmDVhNSalAbr42yXoeU0w8_mo3g(SphereFilter sphereFilter0, Long long0) {
    }

    public void setViewerModeChangeListener(OnViewerModeChangeListener onViewerModeChangeListener0) {
    }

    @Override  // com.dji.industry.pilot.pano.filter.AbstractFilter
    public void uF(int v) {
    }
}

