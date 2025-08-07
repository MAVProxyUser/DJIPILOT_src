package dji.midware.media.opengl.extra;

import dji.midware.media.opengl.GLContextMgr;
import dji.midware.media.opengl.renderer.GLRenderBase;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.microedition.khronos.egl.EGLContext;

public class ExtraRenderThread implements Runnable {
    private static final String TAG;
    private Thread dBO;
    private AtomicBoolean isRunning;
    private ArrayDeque kXN;
    private GLContextMgr kXO;
    private GLContextMgr kXP;
    private GLRenderBase kXQ;
    private EGLContext kXR;
    private int kXS;
    private float[] kXT;
    private int kXU;
    private int kXV;
    private long kXW;
    private final Object lock;
    private int viewportHeight;
    private int viewportWidth;

    public ExtraRenderThread(EGLContext eGLContext0, GLRenderBase gLRenderBase0, int v, float[] arr_f, int v1, int v2) {
    }

    public void CT() {
    }

    public void CU() {
        Object object0 = this.lock;
        synchronized(object0) {
            this.isRunning.set(false);
            this.lock.notifyAll();
            this.dBO = null;
            return;
        }
    }

    public void Rx(int v) {
    }

    public void init() {
    }

    @Override
    public void run() {
    }

    public void setAsyncRenderInterval(String s, int v) {
    }

    public boolean setAsyncRenderSurface(String s, Object object0, int v, int v1, int v2) {
    }

    public int zr(String s) {
    }
}

