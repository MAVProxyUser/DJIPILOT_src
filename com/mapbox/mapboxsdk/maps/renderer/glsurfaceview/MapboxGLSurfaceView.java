package com.mapbox.mapboxsdk.maps.renderer.glsurfaceview;

import android.content.Context;
import android.opengl.GLSurfaceView.EGLConfigChooser;
import android.opengl.GLSurfaceView.EGLContextFactory;
import android.opengl.GLSurfaceView.EGLWindowSurfaceFactory;
import android.opengl.GLSurfaceView.Renderer;
import android.util.AttributeSet;
import android.view.SurfaceHolder.Callback2;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import java.io.Writer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;

public class MapboxGLSurfaceView extends SurfaceView implements SurfaceHolder.Callback2 {
    static class EglHelper {
        private WeakReference ilj;
        EGL10 ilk;
        EGLDisplay ill;
        EGLSurface ilm;
        EGLConfig iln;
        EGLContext ilo;

        private EglHelper(WeakReference weakReference0) {
            this.ilj = weakReference0;
        }

        EglHelper(WeakReference weakReference0, com.mapbox.mapboxsdk.maps.renderer.glsurfaceview.MapboxGLSurfaceView.1 mapboxGLSurfaceView$10) {
        }

        static String Kkkkk(String s, int v) {
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, int v) {
        }

        boolean cwu() {
        }

        GL cwv() {
        }

        public int cww() {
        }

        void cwx() {
        }

        private void cwy() {
        }

        public void finish() {
        }

        public void start() {
        }
    }

    static class GLThread extends Thread {
        private int height;
        private int ieZ;
        private boolean ilA;
        private boolean ilB;
        private ArrayList ilC;
        private boolean ilD;
        private Runnable ilE;
        private EglHelper ilF;
        private WeakReference ilj;
        private boolean ilp;
        private boolean ilq;
        private boolean ilr;
        private boolean ils;
        private boolean ilt;
        private boolean ilu;
        private boolean ilv;
        private boolean ilw;
        private boolean ilx;
        private boolean ily;
        private boolean ilz;
        private boolean paused;
        private int width;

        GLThread(WeakReference weakReference0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwww(Runnable runnable0) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GLThread mapboxGLSurfaceView$GLThread0, boolean z) {
        }

        public void ba(int v, int v1) {
        }

        private void cwA() {
        }

        private void cwB() throws InterruptedException {
        }

        public boolean cwC() {
        }

        private boolean cwD() {
        }

        public void cwE() {
        }

        public void cwF() {
            GLThreadManager mapboxGLSurfaceView$GLThreadManager0 = MapboxGLSurfaceView.cwt();
            synchronized(mapboxGLSurfaceView$GLThreadManager0) {
                this.ils = false;
                MapboxGLSurfaceView.cwt().notifyAll();
                while(!this.ilu) {
                    if(this.ilq) {
                        return;
                    }
                    try {
                        MapboxGLSurfaceView.cwt().wait();
                        continue;
                    }
                    catch(InterruptedException unused_ex) {
                    }
                    Thread.currentThread().interrupt();
                }
                return;
            }
        }

        public void cwG() {
        }

        public void cwH() {
        }

        private void cwz() {
        }

        public int getRenderMode() {
            GLThreadManager mapboxGLSurfaceView$GLThreadManager0 = MapboxGLSurfaceView.cwt();
            synchronized(mapboxGLSurfaceView$GLThreadManager0) {
                return this.ieZ;
            }
        }

        public void onPause() {
        }

        public void onResume() {
        }

        public void queueEvent(Runnable runnable0) {
            GLThreadManager mapboxGLSurfaceView$GLThreadManager0 = MapboxGLSurfaceView.cwt();
            synchronized(mapboxGLSurfaceView$GLThreadManager0) {
                this.ilC.add(runnable0);
                MapboxGLSurfaceView.cwt().notifyAll();
                return;
            }
        }

        public void requestRender() {
        }

        @Override
        public void run() {
        }

        public void setRenderMode(int v) {
        }
    }

    static class GLThreadManager {
        private GLThreadManager() {
        }

        GLThreadManager(com.mapbox.mapboxsdk.maps.renderer.glsurfaceview.MapboxGLSurfaceView.1 mapboxGLSurfaceView$10) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GLThread mapboxGLSurfaceView$GLThread0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GLThread mapboxGLSurfaceView$GLThread0) {
        }
    }

    static class LogWriter extends Writer {
        private StringBuilder VY;

        LogWriter() {
            this.VY = new StringBuilder();
        }

        @Override
        public void close() {
        }

        @Override
        public void flush() {
        }

        private void hd() {
        }

        @Override
        public void write(char[] arr_c, int v, int v1) {
        }
    }

    public interface OnGLSurfaceViewDetachedListener {
        void cwr();
    }

    private static final String TAG;
    private boolean detached;
    private static final GLThreadManager ila;
    private final WeakReference ilb;
    private GLThread ilc;
    private GLSurfaceView.Renderer ild;
    private GLSurfaceView.EGLConfigChooser ile;
    private GLSurfaceView.EGLContextFactory ilf;
    private GLSurfaceView.EGLWindowSurfaceFactory ilg;
    private OnGLSurfaceViewDetachedListener ilh;
    private boolean ili;

    static {
    }

    public MapboxGLSurfaceView(Context context0) {
    }

    public MapboxGLSurfaceView(Context context0, AttributeSet attributeSet0) {
    }

    static GLSurfaceView.Renderer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxGLSurfaceView mapboxGLSurfaceView0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxGLSurfaceView mapboxGLSurfaceView0) {
    }

    static GLSurfaceView.EGLWindowSurfaceFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxGLSurfaceView mapboxGLSurfaceView0) {
        return mapboxGLSurfaceView0.ilg;
    }

    static GLSurfaceView.EGLContextFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxGLSurfaceView mapboxGLSurfaceView0) {
    }

    static GLSurfaceView.EGLConfigChooser Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxGLSurfaceView mapboxGLSurfaceView0) {
        return mapboxGLSurfaceView0.ile;
    }

    private void cws() {
        if(this.ilc == null) {
            return;
        }
        throw new IllegalStateException("setRenderer has already been called for this instance.");
    }

    static GLThreadManager cwt() {
    }

    @Override
    protected void finalize() throws Throwable {
    }

    public boolean getPreserveEGLContextOnPause() {
    }

    public int getRenderMode() {
    }

    private void init() {
    }

    @Override  // android.view.SurfaceView
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.SurfaceView
    protected void onDetachedFromWindow() {
        OnGLSurfaceViewDetachedListener mapboxGLSurfaceView$OnGLSurfaceViewDetachedListener0 = this.ilh;
        if(mapboxGLSurfaceView$OnGLSurfaceViewDetachedListener0 != null) {
            mapboxGLSurfaceView$OnGLSurfaceViewDetachedListener0.cwr();
        }
        GLThread mapboxGLSurfaceView$GLThread0 = this.ilc;
        if(mapboxGLSurfaceView$GLThread0 != null) {
            mapboxGLSurfaceView$GLThread0.cwG();
        }
        this.detached = true;
        super.onDetachedFromWindow();
    }

    public void onPause() {
    }

    public void onResume() {
    }

    public void queueEvent(Runnable runnable0) {
    }

    public void requestRender() {
    }

    public void setDetachedListener(OnGLSurfaceViewDetachedListener mapboxGLSurfaceView$OnGLSurfaceViewDetachedListener0) {
        if(this.ilh == null) {
            this.ilh = mapboxGLSurfaceView$OnGLSurfaceViewDetachedListener0;
            return;
        }
        throw new IllegalArgumentException("Detached from window listener has been already set.");
    }

    public void setEGLConfigChooser(GLSurfaceView.EGLConfigChooser gLSurfaceView$EGLConfigChooser0) {
        this.cws();
        this.ile = gLSurfaceView$EGLConfigChooser0;
    }

    public void setEGLContextFactory(GLSurfaceView.EGLContextFactory gLSurfaceView$EGLContextFactory0) {
    }

    public void setEGLWindowSurfaceFactory(GLSurfaceView.EGLWindowSurfaceFactory gLSurfaceView$EGLWindowSurfaceFactory0) {
    }

    public void setPreserveEGLContextOnPause(boolean z) {
        this.ili = z;
    }

    public void setRenderMode(int v) {
    }

    public void setRenderer(GLSurfaceView.Renderer gLSurfaceView$Renderer0) {
    }

    @Override  // android.view.SurfaceHolder$Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder0, int v, int v1, int v2) {
    }

    @Override  // android.view.SurfaceHolder$Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder0) {
    }

    @Override  // android.view.SurfaceHolder$Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder0) {
    }

    @Override  // android.view.SurfaceHolder$Callback2
    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder0) {
    }

    @Override  // android.view.SurfaceHolder$Callback2
    public void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder0, Runnable runnable0) {
    }

    class com.mapbox.mapboxsdk.maps.renderer.glsurfaceview.MapboxGLSurfaceView.1 {
    }

}

