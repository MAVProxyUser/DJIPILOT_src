package com.dji.industry.pilot.playback.pano.shader;

import com.dji.industry.pilot.playback.pano.util.GLUtils;

public class PassThroughGLShader extends AbstractGLShader {
    private static final String gaY;
    private static final String gaZ;
    private int gba;
    private int gbb;
    private int gbc;
    private int gbd;

    @Override  // com.dji.industry.pilot.playback.pano.shader.AbstractGLShader
    protected void Uuuuuuuuuuuu(String s, String s1) {
        super.Uuuuuuuuuuuu(s, s1);
        if(this.getProgramId() != 0) {
            this.gba = GLUtils.Wwwwwwwwww(this.getProgramId(), "aPosition");
            this.gbb = GLUtils.Wwwwwwwwww(this.getProgramId(), "aTextureCoordinate");
            this.gbc = GLUtils.Wwwwwwwww(this.getProgramId(), "uMVPMatrix");
            this.gbd = GLUtils.Wwwwwwwww(this.getProgramId(), "sTexture");
        }
    }

    public int bxB() {
        return this.gba;
    }

    public int bxC() {
    }

    public int bxD() {
        return this.gbd;
    }

    public int bxE() {
    }

    @Override  // com.dji.industry.pilot.playback.pano.shader.AbstractGLShader
    public void create() {
    }
}

