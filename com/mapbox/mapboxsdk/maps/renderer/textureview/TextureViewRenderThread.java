package com.mapbox.mapboxsdk.maps.renderer.textureview;

import android.graphics.SurfaceTexture;
import android.view.TextureView.SurfaceTextureListener;
import android.view.TextureView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;

class TextureViewRenderThread extends Thread implements TextureView.SurfaceTextureListener {
    static class EGLHolder {
        private static final int EGL_CONTEXT_CLIENT_VERSION;
        private boolean ikD;
        private final WeakReference ilM;
        private EGL10 ilN;
        private EGLConfig ilO;
        private EGLDisplay ilP;
        private EGLContext ilQ;
        private EGLSurface ilR;

        EGLHolder(WeakReference weakReference0, boolean z) {
        }

        static EGLConfig Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EGLHolder textureViewRenderThread$EGLHolder0) {
        }

        static EGLSurface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EGLHolder textureViewRenderThread$EGLHolder0) {
        }

        static EGLContext Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EGLHolder textureViewRenderThread$EGLHolder0) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EGLHolder textureViewRenderThread$EGLHolder0) {
            textureViewRenderThread$EGLHolder0.cwL();
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EGLHolder textureViewRenderThread$EGLHolder0) {
        }

        void cleanup() {
        }

        GL10 cwJ() {
            return (GL10)this.ilQ.getGL();
        }

        boolean cwK() {
        }

        private void cwL() {
        }

        boolean cwu() {
        }

        int cww() {
        }

        private void cwx() {
        }

        void prepare() {
        }

        private void terminate() {
        }
    }

    private static final String TAG;
    private int height;
    private final ArrayList ilC;
    private boolean ilD;
    private final TextureViewMapRenderer ilH;
    private final EGLHolder ilI;
    private SurfaceTexture ilJ;
    private boolean ilK;
    private boolean ilL;
    private boolean ilp;
    private boolean ilq;
    private boolean ilz;
    private final Object lock;
    private boolean paused;
    private int width;

    TextureViewRenderThread(TextureView textureView0, TextureViewMapRenderer textureViewMapRenderer0) {
    }

    void onDestroy() {
        Object object0 = this.lock;
        synchronized(object0) {
            this.ilp = true;
            this.lock.notifyAll();
            while(!this.ilq) {
                try {
                    this.lock.wait();
                    continue;
                }
                catch(InterruptedException unused_ex) {
                }
                Thread.currentThread().interrupt();
            }
            return;
        }
    }

    void onPause() {
    }

    void onResume() {
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture0, int v, int v1) {
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture0) {
        Object object0 = this.lock;
        synchronized(object0) {
            this.ilJ = null;
            this.ilL = true;
            this.ilz = false;
            this.lock.notifyAll();
            return true;
        }
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture0, int v, int v1) {
        Object object0 = this.lock;
        synchronized(object0) {
            this.width = v;
            this.height = v1;
            this.ilD = true;
            this.ilz = true;
            this.lock.notifyAll();
            return;
        }
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture0) {
    }

    void queueEvent(Runnable runnable0) {
    }

    void requestRender() {
    }

    @Override
    public void run() {
    }
}

