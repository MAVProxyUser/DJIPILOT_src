package com.amap.api.mapcore.util;

import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import com.amap.api.maps.model.CrossOverlay.GenerateCrossImageListener;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import java.nio.FloatBuffer;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;

public class y {
    public interface a {
        int getTextureID();
    }

    float[] a;
    float[] b;
    private final IAMapDelegate c;
    private int d;
    private int e;
    private int f;
    private BlockingQueue g;
    private ExecutorService h;
    private boolean i;
    private boolean j;
    private int k;
    private int l;
    private int m;
    private boolean n;
    private volatile EGLContext o;
    private volatile EGLConfig p;
    private EGLDisplay q;
    private EGLContext r;
    private EGLSurface s;
    private f t;
    private FloatBuffer u;
    private FloatBuffer v;
    private a w;
    private GenerateCrossImageListener x;

    public y(IAMapDelegate iAMapDelegate0) {
    }

    static int a(y y0, int v) {
        y0.k = v;
        return v;
    }

    static EGLContext a(y y0, EGLContext eGLContext0) {
    }

    static EGLDisplay a(y y0, EGLDisplay eGLDisplay0) {
        y0.q = eGLDisplay0;
        return eGLDisplay0;
    }

    static void a(y y0) {
    }

    private void a(String s) {
    }

    static boolean a(y y0, boolean z) {
        y0.n = z;
        return z;
    }

    public void a() {

        class com.amap.api.mapcore.util.y.2 implements Runnable {
            final y a;

            com.amap.api.mapcore.util.y.2(y y0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void a(int v, int v1) {

        class com.amap.api.mapcore.util.y.1 implements Runnable {
            final y a;

            com.amap.api.mapcore.util.y.1(y y0) {
            }

            @Override
            public void run() {
                y.a(this.a);
            }
        }

    }

    public void a(a y$a0) {
    }

    public void a(GenerateCrossImageListener crossOverlay$GenerateCrossImageListener0) {
    }

    static boolean b(y y0) {
    }

    public void b() {
    }

    public void b(int v, int v1) {
    }

    static int c(y y0) {
    }

    public boolean c() {
        return this.j;
    }

    private void d() {
    }

    static boolean d(y y0) {
    }

    static GenerateCrossImageListener e(y y0) {
    }

    private void e() {
    }

    static int f(y y0) {
    }

    private void f() {
    }

    static int g(y y0) {
    }

    private void g() {
    }

    static void h(y y0) {
        y0.f();
    }

    static boolean i(y y0) {
    }

    static EGLContext j(y y0) {
    }

    static EGLDisplay k(y y0) {
    }

    static EGLSurface l(y y0) {
    }
}

