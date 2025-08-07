package com.amap.api.mapcore.util;

import android.graphics.Color;
import android.view.SurfaceHolder;
import com.autonavi.base.amap.api.mapcore.IGLSurfaceView;
import com.autonavi.base.amap.mapcore.AMapNativeRenderer;
import java.nio.FloatBuffer;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;

public class dy {
    public static class a extends dw {
        protected int a;
        protected int b;
        protected int c;
        protected int d;
        protected int e;
        protected int f;
        private static int g;
        private int[] h;

        static {
        }

        public a(int v, int v1, int v2, int v3, int v4, int v5) {
        }

        private int a(EGL10 eGL100, EGLDisplay eGLDisplay0, EGLConfig eGLConfig0, int v, int v1) {
        }

        private c a(EGL10 eGL100, EGLDisplay eGLDisplay0) {
        }

        private int[] a(int v, boolean z) {
        }

        public EGLConfig a(EGL10 eGL100, EGLDisplay eGLDisplay0, EGLConfig[] arr_eGLConfig) {
        }

        @Override  // com.amap.api.mapcore.util.dw
        public EGLConfig chooseConfig(EGL10 eGL100, EGLDisplay eGLDisplay0) {
        }
    }

    public static class b extends dx {
        @Override  // com.amap.api.mapcore.util.dx
        public EGLContext createContext(EGL10 eGL100, EGLDisplay eGLDisplay0, EGLConfig eGLConfig0) {
        }

        @Override  // com.amap.api.mapcore.util.dx
        public void destroyContext(EGL10 eGL100, EGLDisplay eGLDisplay0, EGLContext eGLContext0) {
        }
    }

    static class c {
        public int[] a;
        public int[] b;

        private c() {
        }

        c(com.amap.api.mapcore.util.dy.1 dy$10) {
        }
    }

    private static float[] a;

    static {
    }

    private static void a(e de$e0, int v, int v1, FloatBuffer floatBuffer0, float f, int v2, int v3, float[] arr_f) {
    }

    private static void a(e de$e0, int v, int v1, FloatBuffer floatBuffer0, float f, int v2, float[] arr_f) {
    }

    public static void a(e de$e0, int v, int v1, FloatBuffer floatBuffer0, float f, int v2, float[] arr_f, float f1, int v3, float f2, boolean z) {
    }

    public static void a(e de$e0, int v, int v1, FloatBuffer floatBuffer0, float f, int v2, float[] arr_f, float f1, int v3, float f2, boolean z, boolean z1) {
    }

    private static void a(e de$e0, int v, int v1, FloatBuffer floatBuffer0, float f, int v2, float[] arr_f, int v3, float f1) {
    }

    public static void a(e de$e0, int v, int v1, FloatBuffer floatBuffer0, float f, FloatBuffer floatBuffer1, int v2, int v3, float[] arr_f, int v4, float f1, float f2, int v5, int v6, boolean z) {
        if((z) && v4 != -1) {
            try {
                float f3 = ((float)Color.alpha(v1)) / 255.0f;
                float f4 = ((float)Color.red(v1)) / 255.0f;
                float f5 = ((float)Color.green(v1)) / 255.0f;
                float f6 = ((float)Color.blue(v1)) / 255.0f;
                if(v2 < 3) {
                    return;
                }
                if(floatBuffer0 == null || floatBuffer0.limit() < v2 * 3) {
                    return;
                }
                if(dy.a == null || dy.a.length < v2 * 3) {
                    dy.a = new float[v2 * 3];
                }
                floatBuffer0.get(dy.a, 0, v2 * 3);
                AMapNativeRenderer.nativeDrawLineByTextureID(dy.a, v2 * 3, f2 * f, v4, f1, f4, f5, f6, f3, 0.0f, false, true, false, arr_f, v5, v6, true);
            }
            catch(Throwable unused_ex) {
                dy.b(de$e0, 2, v1, floatBuffer0, f, v2, arr_f);
            }
            return;
        }
        dy.b(de$e0, 2, v1, floatBuffer0, f, v2, arr_f);
    }

    public static void a(e de$e0, int v, int v1, FloatBuffer floatBuffer0, float f, FloatBuffer floatBuffer1, int v2, int v3, float[] arr_f, int v4, float f1, float f2, int v5, int v6, boolean z, boolean z1) {
    }

    public static void a(IGLSurfaceView iGLSurfaceView0, int v, int v1, int v2, int v3, int v4, int v5) {
        if(v3 > 0) {
            SurfaceHolder surfaceHolder0 = iGLSurfaceView0.getHolder();
            if(surfaceHolder0 != null) {
                surfaceHolder0.setFormat(-3);
            }
        }
        iGLSurfaceView0.setEGLContextFactory(new b());
        iGLSurfaceView0.setEGLConfigChooser(new a(v, v1, v2, v3, v4, v5));
    }

    public static void a(String s) {
    }

    private static void b(e de$e0, int v, int v1, FloatBuffer floatBuffer0, float f, int v2, float[] arr_f) {
    }

    class com.amap.api.mapcore.util.dy.1 {
    }

}

