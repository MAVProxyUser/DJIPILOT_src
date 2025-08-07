package com.autonavi.base.ae.gmap;

import android.opengl.GLSurfaceView.Renderer;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.autonavi.amap.mapcore.interfaces.IAMap;
import java.util.concurrent.atomic.AtomicLong;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public class GLMapRender implements GLSurfaceView.Renderer {
    public static final int ANIMATION_TICK_COUNT;
    public static final int LONG_LONG_TICK_COUNT;
    public static final int LONG_TICK_COUNT;
    private static final int MAP_RENDER_MSG_RUNNABLE_ONGLTHREAD;
    private static final int MAP_RENDER_MSG_SURFACE_RENDER;
    public static final int NORMAL_TICK_COUNT;
    public static final int RENDER_FPS_ANIMATION;
    public static final int RENDER_FPS_GESTURE_ACTION;
    static final int RENDER_FPS_MAX;
    public static final int RENDER_FPS_NAVI;
    public static final int RENDER_FPS_NORMAL;
    static final long RENDER_TIMMER_DIFF_MIN;
    static final String TAG;
    private volatile AtomicLong mDrawFrameTickCount;
    public IAMap mGLMapView;
    private Handler mGLRenderHandler;
    private HandlerThread mGLRenderThread;
    private volatile boolean mIsRendPause;
    private boolean mIsTrafficMode;
    private long mLastFrameTime;
    public volatile boolean mSurfacedestoryed;
    private int mTargetFrameDurationMillis;
    private float mTargetRenderFPS;

    public GLMapRender(IAMap iAMap0) {
    }

    static boolean access$000(GLMapRender gLMapRender0) {
    }

    private void drawSingleFrame(GL10 gL100) {
        try {
            this.mGLMapView.drawFrame(gL100);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    public boolean isRenderPause() {
    }

    public void onAttachedToWindow() {

        class com.autonavi.base.ae.gmap.GLMapRender.1 extends Handler {
            com.autonavi.base.ae.gmap.GLMapRender.1(GLMapRender gLMapRender0, Looper looper0) {
            }

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
            }
        }

    }

    public void onDetachedFromWindow() {
    }

    @Override  // android.opengl.GLSurfaceView$Renderer
    public void onDrawFrame(GL10 gL100) {
    }

    @Override  // android.opengl.GLSurfaceView$Renderer
    public void onSurfaceChanged(GL10 gL100, int v, int v1) {
    }

    @Override  // android.opengl.GLSurfaceView$Renderer
    public void onSurfaceCreated(GL10 gL100, EGLConfig eGLConfig0) {
        this.mIsRendPause = false;
        this.mSurfacedestoryed = false;
        this.mGLMapView.createSurface(gL100, eGLConfig0);
    }

    public void onSurfaceDestory() {
    }

    public void renderPause() {
    }

    public void renderResume() {
    }

    public void resetTickCount(int v) {
    }

    public void sendToRenderEvent(Runnable runnable0) {
        if(this.mGLRenderHandler != null && (this.mGLRenderThread != null && (this.mGLRenderThread.isAlive()))) {
            this.mGLRenderHandler.post(runnable0);
        }
    }

    public void setRenderFps(float f) {
    }

    public void setTrafficMode(boolean z) {
    }
}

