package com.autonavi.base.amap.api.mapcore;

import android.opengl.GLSurfaceView.Renderer;
import android.view.SurfaceHolder;
import android.view.ViewParent;
import com.amap.api.mapcore.util.dw;
import com.amap.api.mapcore.util.dx;

public interface IGLSurfaceView {
    int getHeight();

    SurfaceHolder getHolder();

    ViewParent getParent();

    int getRenderMode();

    int getWidth();

    boolean isEnabled();

    void onDetachedGLThread();

    boolean post(Runnable arg1);

    boolean postDelayed(Runnable arg1, long arg2);

    void queueEvent(Runnable arg1);

    void requestRender();

    void setBackgroundColor(int arg1);

    void setEGLConfigChooser(dw arg1);

    void setEGLContextFactory(dx arg1);

    void setRenderMode(int arg1);

    void setRenderer(GLSurfaceView.Renderer arg1);

    void setVisibility(int arg1);

    void setZOrderOnTop(boolean arg1);
}

