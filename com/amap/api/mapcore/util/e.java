package com.amap.api.mapcore.util;

import android.content.Context;
import android.opengl.GLSurfaceView.Renderer;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.autonavi.base.ae.gmap.GLMapRender;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.api.mapcore.IGLSurfaceView;

public class e extends GLSurfaceView implements IGLSurfaceView {
    protected boolean a;
    private IAMapDelegate b;
    private GLMapRender c;

    public e(Context context0) {
    }

    public e(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.b = null;
        this.c = null;
        this.a = false;
        dy.a(this, 5, 6, 5, 0, 16, 8);
        this.b = new c(this, context0, attributeSet0);
    }

    static GLMapRender a(e e0) {
    }

    public IAMapDelegate a() {
    }

    @Override  // android.opengl.GLSurfaceView
    protected void onAttachedToWindow() {
    }

    @Override  // android.opengl.GLSurfaceView
    protected void onDetachedFromWindow() {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IGLSurfaceView
    public void onDetachedGLThread() {
    }

    @Override  // android.opengl.GLSurfaceView
    public void onPause() {
        if(!this.c.mSurfacedestoryed) {
            this.queueEvent(new Runnable() {
                final e a;

                {
                    e.this = e0;
                    super();
                }

                @Override
                public void run() {
                }
            });
            for(int v = 0; !this.c.mSurfacedestoryed && v < 20; ++v) {
                try {
                    Thread.sleep(50L);
                }
                catch(InterruptedException unused_ex) {
                }
            }
        }
        super.onPause();
    }

    @Override  // android.opengl.GLSurfaceView
    public void onResume() {
    }

    @Override  // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // android.view.SurfaceView
    protected void onWindowVisibilityChanged(int v) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IGLSurfaceView
    public void setEGLConfigChooser(dw dw0) {
    }

    @Override  // com.autonavi.base.amap.api.mapcore.IGLSurfaceView
    public void setEGLContextFactory(dx dx0) {
    }

    @Override  // android.opengl.GLSurfaceView, com.autonavi.base.amap.api.mapcore.IGLSurfaceView
    public void setRenderer(GLSurfaceView.Renderer gLSurfaceView$Renderer0) {
    }
}

