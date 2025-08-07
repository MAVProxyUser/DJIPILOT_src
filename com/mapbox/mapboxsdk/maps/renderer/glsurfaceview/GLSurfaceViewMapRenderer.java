package com.mapbox.mapboxsdk.maps.renderer.glsurfaceview;

import android.content.Context;
import android.opengl.GLSurfaceView.Renderer;
import com.mapbox.mapboxsdk.maps.renderer.MapRenderer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public class GLSurfaceViewMapRenderer extends MapRenderer implements GLSurfaceView.Renderer {
    private final MapboxGLSurfaceView ikY;

    public GLSurfaceViewMapRenderer(Context context0, MapboxGLSurfaceView mapboxGLSurfaceView0, String s) {

        class com.mapbox.mapboxsdk.maps.renderer.glsurfaceview.GLSurfaceViewMapRenderer.1 implements OnGLSurfaceViewDetachedListener {
            final GLSurfaceViewMapRenderer ikZ;

            com.mapbox.mapboxsdk.maps.renderer.glsurfaceview.GLSurfaceViewMapRenderer.1(GLSurfaceViewMapRenderer gLSurfaceViewMapRenderer0) {
            }

            @Override  // com.mapbox.mapboxsdk.maps.renderer.glsurfaceview.MapboxGLSurfaceView$OnGLSurfaceViewDetachedListener
            public void cwr() {
                GLSurfaceViewMapRenderer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ikZ);
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GLSurfaceViewMapRenderer gLSurfaceViewMapRenderer0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.renderer.MapRenderer
    public void onDestroy() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.renderer.MapRenderer, android.opengl.GLSurfaceView$Renderer
    public void onDrawFrame(GL10 gL100) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.renderer.MapRenderer
    public void onPause() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.renderer.MapRenderer
    public void onResume() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.renderer.MapRenderer
    public void onStart() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.renderer.MapRenderer
    public void onStop() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.renderer.MapRenderer, android.opengl.GLSurfaceView$Renderer
    public void onSurfaceChanged(GL10 gL100, int v, int v1) {
        super.onSurfaceChanged(gL100, v, v1);
    }

    @Override  // com.mapbox.mapboxsdk.maps.renderer.MapRenderer, android.opengl.GLSurfaceView$Renderer
    public void onSurfaceCreated(GL10 gL100, EGLConfig eGLConfig0) {
        super.onSurfaceCreated(gL100, eGLConfig0);
    }

    @Override  // com.mapbox.mapboxsdk.maps.renderer.MapRenderer
    public void onSurfaceDestroyed() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.renderer.MapRendererScheduler
    public void queueEvent(Runnable runnable0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.renderer.MapRendererScheduler
    public void requestRender() {
    }
}

