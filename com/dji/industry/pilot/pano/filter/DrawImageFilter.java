package com.dji.industry.pilot.pano.filter;

import android.graphics.Bitmap;
import com.dji.industry.pilot.pano.object.Plane;
import com.dji.industry.pilot.pano.shader.PassThroughGLShader;
import com.dji.industry.pilot.pano.texture.BitmapTexture;

public class DrawImageFilter extends AbstractFilter {
    private Bitmap gaA;
    private final Plane gaB;
    private PassThroughGLShader gaC;
    protected float[] gaD;
    private static final float[] gax;
    private static final float[] gay;
    private final BitmapTexture gaz;

    static {
    }

    public DrawImageFilter(Bitmap bitmap0) {
        this.gaD = new float[16];
        this.gaA = bitmap0;
        this.gaz = new BitmapTexture();
        this.gaB = new Plane(DrawImageFilter.gax, DrawImageFilter.gay);
        this.gaC = new PassThroughGLShader();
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

