package com.amap.api.mapcore.util;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLSurfaceView.Renderer;
import android.util.AttributeSet;
import android.view.TextureView.SurfaceTextureListener;
import android.view.TextureView;
import java.io.Writer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;
import javax.microedition.khronos.opengles.GL;

public class n extends TextureView implements TextureView.SurfaceTextureListener {
    abstract class a implements e {
        protected int[] a;
        final n b;

        public a(n n0, int[] arr_v) {
        }

        private int[] a(int[] arr_v) {
        }

        abstract EGLConfig a(EGL10 arg1, EGLDisplay arg2, EGLConfig[] arg3);

        @Override  // com.amap.api.mapcore.util.n$e
        public EGLConfig chooseConfig(EGL10 eGL100, EGLDisplay eGLDisplay0) {
        }
    }

    class b extends a {
        protected int c;
        protected int d;
        protected int e;
        protected int f;
        protected int g;
        protected int h;
        final n i;
        private int[] j;

        public b(n n0, int v, int v1, int v2, int v3, int v4, int v5) {
        }

        private int a(EGL10 eGL100, EGLDisplay eGLDisplay0, EGLConfig eGLConfig0, int v, int v1) {
        }

        @Override  // com.amap.api.mapcore.util.n$a
        public EGLConfig a(EGL10 eGL100, EGLDisplay eGLDisplay0, EGLConfig[] arr_eGLConfig) {
        }
    }

    class c implements f {
        final n a;

        private c(n n0) {
        }

        c(n n0, com.amap.api.mapcore.util.n.1 n$10) {
        }

        @Override  // com.amap.api.mapcore.util.n$f
        public EGLContext createContext(EGL10 eGL100, EGLDisplay eGLDisplay0, EGLConfig eGLConfig0) {
        }

        @Override  // com.amap.api.mapcore.util.n$f
        public void destroyContext(EGL10 eGL100, EGLDisplay eGLDisplay0, EGLContext eGLContext0) {
        }
    }

    static class d implements g {
        private d() {
        }

        d(com.amap.api.mapcore.util.n.1 n$10) {
        }

        @Override  // com.amap.api.mapcore.util.n$g
        public EGLSurface a(EGL10 eGL100, EGLDisplay eGLDisplay0, EGLConfig eGLConfig0, Object object0) {
        }

        @Override  // com.amap.api.mapcore.util.n$g
        public void a(EGL10 eGL100, EGLDisplay eGLDisplay0, EGLSurface eGLSurface0) {
        }
    }

    public interface e {
        EGLConfig chooseConfig(EGL10 arg1, EGLDisplay arg2);
    }

    public interface f {
        EGLContext createContext(EGL10 arg1, EGLDisplay arg2, EGLConfig arg3);

        void destroyContext(EGL10 arg1, EGLDisplay arg2, EGLContext arg3);
    }

    public interface g {
        EGLSurface a(EGL10 arg1, EGLDisplay arg2, EGLConfig arg3, Object arg4);

        void a(EGL10 arg1, EGLDisplay arg2, EGLSurface arg3);
    }

    static class h {
        EGL10 a;
        EGLDisplay b;
        EGLSurface c;
        EGLConfig d;
        EGLContext e;
        private WeakReference f;

        public h(WeakReference weakReference0) {
        }

        private void a(String s) {
        }

        public static void a(String s, int v) {
        }

        public static void a(String s, String s1, int v) {
        }

        public void a() {
        }

        public static String b(String s, int v) {
        }

        public boolean b() {
        }

        GL c() {
        }

        public int d() {
        }

        public void e() {
        }

        public void f() {
        }

        private void g() {
            if(this.c != null && this.c != EGL10.EGL_NO_SURFACE) {
                this.a.eglMakeCurrent(this.b, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_CONTEXT);
                n n0 = (n)this.f.get();
                if(n0 != null) {
                    n.d(n0).a(this.a, this.b, this.c);
                }
                this.c = null;
            }
        }
    }

    static class i extends Thread {
        private boolean a;
        private boolean b;
        private boolean c;
        private boolean d;
        private boolean e;
        private boolean f;
        private boolean g;
        private boolean h;
        private boolean i;
        private boolean j;
        private boolean k;
        private int l;
        private int m;
        private int n;
        private boolean o;
        private boolean p;
        private ArrayList q;
        private boolean r;
        private h s;
        private WeakReference t;

        i(WeakReference weakReference0) {
        }

        static boolean a(i n$i0, boolean z) {
        }

        public void a(int v) {
        }

        public void a(int v, int v1) {
        }

        public void a(Runnable runnable0) {
        }

        public boolean a() {
        }

        public int b() {
        }

        public void c() {
        }

        public void d() {
        }

        public void e() {
        }

        public void f() {
        }

        public void g() {
            j n$j0 = n.d();
            synchronized(n$j0) {
                this.c = false;
                this.o = true;
                this.p = false;
                n.d().notifyAll();
                while(!this.b && (this.d)) {
                    if(this.p) {
                        return;
                    }
                    try {
                        n.d().wait();
                        continue;
                    }
                    catch(InterruptedException unused_ex) {
                    }
                    Thread.currentThread().interrupt();
                }
                return;
            }
        }

        public void h() {
        }

        public void i() {
        }

        public int j() {
        }

        public int k() {
        }

        private void l() {
        }

        private void m() {
        }

        private void n() throws InterruptedException {
        }

        private boolean o() {
        }

        @Override
        public void run() {
        }
    }

    static class j {
        private static String a;
        private boolean b;
        private int c;
        private boolean d;
        private boolean e;
        private boolean f;
        private i g;

        static {
        }

        private j() {
        }

        j(com.amap.api.mapcore.util.n.1 n$10) {
        }

        public void a(i n$i0) {
        }

        public void a(GL10 gL100) {
        }

        public boolean a() {
        }

        public boolean b() {
        }

        public boolean b(i n$i0) {
            if(this.g != n$i0 && this.g != null) {
                this.c();
                if(this.e) {
                    return true;
                }
                i n$i1 = this.g;
                if(n$i1 != null) {
                    n$i1.i();
                }
                return false;
            }
            this.g = n$i0;
            this.notifyAll();
            return true;
        }

        private void c() {
        }

        public void c(i n$i0) {
            if(this.g == n$i0) {
                this.g = null;
            }
            this.notifyAll();
        }
    }

    public interface k {
        GL a(GL arg1);
    }

    static class l extends Writer {
        private StringBuilder a;

        private void a() {
        }

        @Override
        public void close() {
        }

        @Override
        public void flush() {
        }

        @Override
        public void write(char[] arr_c, int v, int v1) {
        }
    }

    class m extends b {
        final n j;

        public m(n n0, boolean z) {
        }
    }

    private static final j a;
    private final WeakReference b;
    private i c;
    private GLSurfaceView.Renderer d;
    private boolean e;
    private e f;
    private f g;
    private g h;
    private k i;
    private int j;
    private int k;
    private boolean l;

    static {
    }

    public n(Context context0, AttributeSet attributeSet0) {
    }

    static int a(n n0) {
    }

    private void a() {
    }

    public void a(e n$e0) {
    }

    public void a(f n$f0) {
    }

    static e b(n n0) {
    }

    public void b() {
    }

    static f c(n n0) {
        return n0.g;
    }

    public void c() {
    }

    static g d(n n0) {
    }

    static j d() {
    }

    static k e(n n0) {
    }

    private void e() {
    }

    static int f(n n0) {
        return n0.j;
    }

    @Override
    protected void finalize() throws Throwable {
    }

    static boolean g(n n0) {
    }

    public int getRenderMode() {
    }

    static GLSurfaceView.Renderer h(n n0) {
    }

    @Override  // android.view.TextureView
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
        this.onSurfaceTextureSizeChanged(this.getSurfaceTexture(), v2 - v, v3 - v1);
        super.onLayout(z, v, v1, v2, v3);
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture0, int v, int v1) {
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture0) {
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture0, int v, int v1) {
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture0) {
    }

    public void queueEvent(Runnable runnable0) {
    }

    public void requestRender() {
    }

    public void setRenderMode(int v) {
    }

    public void setRenderer(GLSurfaceView.Renderer gLSurfaceView$Renderer0) {
    }

    class com.amap.api.mapcore.util.n.1 {
    }

}

