package com.dji.industry.pilot.pano.filter;

import android.opengl.GLES30;
import com.dji.industry.pilot.pano.util.GLUtils;
import java.util.List;

public abstract class AbstractFilterGroup extends AbstractFilter {
    private final List deh;
    private int[] gav;
    private int[] gaw;

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AbstractFilter abstractFilter0) {
    }

    @Override  // com.dji.industry.pilot.pano.filter.AbstractFilter
    public void ad(int v, int v1) {
    }

    private void bxs() {
        int[] arr_v = this.gav;
        if(arr_v != null) {
            GLES30.glDeleteFramebuffers(arr_v.length, arr_v, 0);
            GLUtils.kE("glDeleteFramebuffers");
            this.gav = null;
        }
        int[] arr_v1 = this.gaw;
        if(arr_v1 != null) {
            GLES30.glDeleteTextures(arr_v1.length, arr_v1, 0);
            GLUtils.kE("glDeleteTextures");
            this.gaw = null;
        }
    }

    private void bxt() {
    }

    @Override  // com.dji.industry.pilot.pano.filter.AbstractFilter
    public void destroy() {
    }

    @Override  // com.dji.industry.pilot.pano.filter.AbstractFilter
    public void initialize() {
    }

    @Override  // com.dji.industry.pilot.pano.filter.AbstractFilter
    public void uF(int v) {
    }
}

