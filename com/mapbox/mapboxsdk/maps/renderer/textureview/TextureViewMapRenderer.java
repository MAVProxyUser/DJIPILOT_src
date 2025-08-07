package com.mapbox.mapboxsdk.maps.renderer.textureview;

import android.content.Context;
import android.view.TextureView;
import com.mapbox.mapboxsdk.maps.renderer.MapRenderer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public class TextureViewMapRenderer extends MapRenderer {
    private boolean ikD;
    private TextureViewRenderThread ilG;

    public TextureViewMapRenderer(Context context0, TextureView textureView0, String s, boolean z) {
    }

    public boolean cwI() {
        return this.ikD;
    }

    @Override  // com.mapbox.mapboxsdk.maps.renderer.MapRenderer
    public void onDestroy() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.renderer.MapRenderer
    public void onDrawFrame(GL10 gL100) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.renderer.MapRenderer
    public void onStart() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.renderer.MapRenderer
    public void onStop() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.renderer.MapRenderer
    public void onSurfaceChanged(GL10 gL100, int v, int v1) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.renderer.MapRenderer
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
        this.ilG.requestRender();
    }
}

