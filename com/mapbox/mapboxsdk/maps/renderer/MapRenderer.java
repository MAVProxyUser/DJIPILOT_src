package com.mapbox.mapboxsdk.maps.renderer;

import android.content.Context;
import com.mapbox.mapboxsdk.maps.MapboxMap.OnFpsChangedListener;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public abstract class MapRenderer implements MapRendererScheduler {
    private static final String TAG;
    private double expectedRenderTime;
    private long nativePtr;
    private OnFpsChangedListener onFpsChangedListener;
    private long timeElapsed;

    static {
    }

    public MapRenderer(Context context0, String s) {
    }

    @Override
    protected native void finalize() throws Throwable {
    }

    private native void nativeInitialize(MapRenderer arg1, float arg2, String arg3) {
    }

    private native void nativeOnSurfaceChanged(int arg1, int arg2) {
    }

    private native void nativeOnSurfaceCreated() {
    }

    private native void nativeOnSurfaceDestroyed() {
    }

    private native void nativeRender() {
    }

    public native void nativeReset() {
    }

    public void onDestroy() {
    }

    protected void onDrawFrame(GL10 gL100) {
    }

    public void onPause() {
    }

    public void onResume() {
    }

    public void onStart() {
    }

    public void onStop() {
    }

    protected void onSurfaceChanged(GL10 gL100, int v, int v1) {
        gL100.glViewport(0, 0, v, v1);
        this.nativeOnSurfaceChanged(v, v1);
    }

    protected void onSurfaceCreated(GL10 gL100, EGLConfig eGLConfig0) {
    }

    protected void onSurfaceDestroyed() {
        this.nativeOnSurfaceDestroyed();
    }

    void queueEvent(MapRendererRunnable mapRendererRunnable0) {
    }

    public void setMaximumFps(int v) {
    }

    public void setOnFpsChangedListener(OnFpsChangedListener mapboxMap$OnFpsChangedListener0) {
    }

    private void updateFps() {
    }
}

