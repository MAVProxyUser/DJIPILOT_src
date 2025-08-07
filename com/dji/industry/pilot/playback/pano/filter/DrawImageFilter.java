package com.dji.industry.pilot.playback.pano.filter;

import android.graphics.Bitmap;
import com.dji.industry.pilot.playback.pano.object.Plane;
import com.dji.industry.pilot.playback.pano.shader.PassThroughGLShader;
import com.dji.industry.pilot.playback.pano.texture.BitmapTexture;

public class DrawImageFilter extends AbstractFilter {
    private Bitmap gaA;
    protected float[] gaD;
    private static final float[] gax;
    private static final float[] gay;
    private final BitmapTexture ggg;
    private final Plane ggh;
    private PassThroughGLShader ggi;

    static {
    }

    public DrawImageFilter(Bitmap bitmap0) {
        this.gaD = new float[16];
        this.gaA = bitmap0;
        this.ggg = new BitmapTexture();
        this.ggh = new Plane(DrawImageFilter.gax, DrawImageFilter.gay);
        this.ggi = new PassThroughGLShader();
    }

    @Override  // com.dji.industry.pilot.playback.pano.filter.AbstractFilter
    public void destroy() {
    }

    @Override  // com.dji.industry.pilot.playback.pano.filter.AbstractFilter
    public void initialize() {
    }

    @Override  // com.dji.industry.pilot.playback.pano.filter.AbstractFilter
    public void uF(int v) {
    }
}

