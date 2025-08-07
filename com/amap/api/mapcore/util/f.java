package com.amap.api.mapcore.util;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLSurfaceView.Renderer;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import com.amap.api.maps.MapsInitializer;
import com.autonavi.base.ae.gmap.GLMapRender;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.api.mapcore.IGLSurfaceView;

public class f extends n implements IGLSurfaceView {
    protected boolean a;
    private IAMapDelegate b;
    private GLMapRender c;

    public f(Context context0) {
    }

    public f(Context context0, AttributeSet attributeSet0) {
    }

    static GLMapRender a(f f0) {
    }

    public IAMapDelegate a() {
    }

    @Override  // com.amap.api.mapcore.util.n
    public void b() {

        class com.amap.api.mapcore.util.f.1 implements Runnable {
            final f a;

            com.amap.api.mapcore.util.f.1(f f0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.amap.api.mapcore.util.n
    public void c() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IGLSurfaceView
    public SurfaceHolder getHolder() {
    }

    @Override  // com.amap.api.mapcore.util.n
    protected void onAttachedToWindow() {
    }

    @Override  // com.amap.api.mapcore.util.n
    protected void onDetachedFromWindow() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IGLSurfaceView
    public void onDetachedGLThread() {
        this.b();
        try {
            if(this.c != null) {
                this.c.onDetachedFromWindow();
            }
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
        super.onDetachedFromWindow();
    }

    @Override  // com.amap.api.mapcore.util.n
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture0) {
        this.requestRender();
        try {
            if(MapsInitializer.getTextureDestroyRender()) {
                Thread.sleep(100L);
                return super.onSurfaceTextureDestroyed(surfaceTexture0);
            }
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return super.onSurfaceTextureDestroyed(surfaceTexture0);
        }
        return super.onSurfaceTextureDestroyed(surfaceTexture0);
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.view.View
    protected void onWindowVisibilityChanged(int v) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IGLSurfaceView
    public void setEGLConfigChooser(dw dw0) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IGLSurfaceView
    public void setEGLContextFactory(dx dx0) {
    }

    @Override  // com.amap.api.mapcore.util.n, com.autonavi.base.amap.api.mapcore.IGLSurfaceView
    public void setRenderer(GLSurfaceView.Renderer gLSurfaceView$Renderer0) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IGLSurfaceView
    public void setZOrderOnTop(boolean z) {
    }
}

