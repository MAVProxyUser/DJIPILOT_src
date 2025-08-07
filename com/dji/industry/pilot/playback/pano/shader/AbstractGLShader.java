package com.dji.industry.pilot.playback.pano.shader;

import android.opengl.GLES30;
import com.dji.industry.pilot.playback.pano.util.GLUtils;

public abstract class AbstractGLShader {
    private static final String TAG;
    private int gaX;

    protected void Uuuuuuuuuuuu(String s, String s1) {
    }

    private static int Wwwwwwwwwww(int v, String s) {
        int v1 = GLES30.glCreateShader(v);
        GLUtils.kE(("glCreateShader: " + v));
        GLES30.glShaderSource(v1, s);
        GLUtils.kE(("glShaderSource: " + v));
        GLES30.glCompileShader(v1);
        int[] arr_v = new int[1];
        GLES30.glGetShaderiv(v1, 0x8B81, arr_v, 0);
        if(arr_v[0] != 1) {
            GLUtils.loge(("Could not compile shader " + v + ": " + GLES30.glGetShaderInfoLog(v1)));
            GLES30.glDeleteShader(v1);
            return 0;
        }
        return v1;
    }

    public void bxA() {
    }

    public abstract void create();

    public void destory() {
        GLES30.glDeleteProgram(this.getProgramId());
        this.gaX = 0;
    }

    protected int getProgramId() {
    }
}

