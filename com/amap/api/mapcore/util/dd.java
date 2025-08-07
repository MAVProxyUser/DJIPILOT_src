package com.amap.api.mapcore.util;

import android.opengl.GLES20;

public class dd {
    private boolean a;
    public int d;
    public int e;
    public int f;

    public int a(int v, String s) {
    }

    public void a() {
    }

    protected boolean a(String s) {
        this.d = this.d(s);
        return this.d != 0;
    }

    protected boolean a(String s, String s1) {
    }

    protected int b(String s) {
        return GLES20.glGetAttribLocation(this.d, s);
    }

    public int b(String s, String s1) {
    }

    public void b() {
    }

    protected int c(String s) {
    }

    public boolean c() {
        return this.a;
    }

    public int d(String s) {
        String s1 = dr.a(("amap_sdk_shaders/" + s));
        if(s1 != null) {
            int v = s1.indexOf(36);
            if(v >= 0 && s1.charAt(v + 1) == 36) {
                return this.b(s1.substring(0, v), s1.substring(v + 2));
            }
            throw new IllegalArgumentException("not a shader file " + ("amap_sdk_shaders/" + s));
        }
        throw new IllegalArgumentException("shader file not found: " + ("amap_sdk_shaders/" + s));
    }
}

