package com.amap.api.mapcore.util;

import android.opengl.GLES20;
import com.autonavi.base.amap.mapcore.gles.AMapNativeGLShaderManager;

public class de {
    public static class a extends dd {
        String a;
        String b;
        public int c;
        public int g;
        public int h;
        public int i;
        public int j;
        public int k;

    }

    public static class b extends dd {
        String a;
        String b;
        public int c;
        public int g;
        public int h;

        public b() {
            this.a = "precision highp float;\n        attribute vec3 aVertex;//顶点数组,三维坐标\n        attribute vec2 aTexture;\n        uniform mat4 aMVPMatrix;//mvp矩阵\n        varying vec2 texture;//\n        void main(){\n            gl_Position = aMVPMatrix * vec4(aVertex, 1.0);\n            texture = aTexture;\n        }";
            this.b = "        precision highp float;\n        varying vec2 texture;//\n        uniform sampler2D aTextureUnit0;//纹理id\n        void main(){\n            gl_FragColor = texture2D(aTextureUnit0, texture);\n        }";
            if(!this.a(this.a, this.b)) {
                return;
            }
            this.c = GLES20.glGetAttribLocation(this.d, "aVertex");
            this.h = GLES20.glGetAttribLocation(this.d, "aTexture");
            this.g = GLES20.glGetUniformLocation(this.d, "aMVPMatrix");
        }
    }

    public static class c extends dd {
        public int a;
        public int b;
        public int c;
        public int g;
        public int h;

        c(String s) {
        }
    }

    public static class d extends dd {
        public int a;
        public int b;
        public int c;
        public int g;
        public int h;

        d(String s) {
        }
    }

    public static class e extends dd {
        public int a;
        public int b;
        public int c;

        e(String s) {
        }
    }

    public static class f extends dd {
        public int a;
        public int b;
        public int c;

        f(String s) {
        }
    }

    private d a;
    private f b;
    private c c;
    private e d;
    private a e;
    private b f;
    private long g;

    public de() {
        this.g = 0L;
        this.g = AMapNativeGLShaderManager.nativeCreateGLShaderManager();
    }

    public long a() {
    }

    public dd a(int v) {
    }

    public void b() {
    }

    private dd c() {
    }

    private dd d() {
        dd dd0;
        synchronized(this) {
            if(this.b == null) {
                this.b = new f("texture.glsl");
            }
            dd0 = this.b;
        }
        return dd0;
    }

    private dd e() {
    }

    private dd f() {
        dd dd0;
        synchronized(this) {
            if(this.d == null) {
                this.d = new e("point.glsl");
            }
            dd0 = this.d;
        }
        return dd0;
    }

    private a g() {
    }

    private dd h() {
    }
}

