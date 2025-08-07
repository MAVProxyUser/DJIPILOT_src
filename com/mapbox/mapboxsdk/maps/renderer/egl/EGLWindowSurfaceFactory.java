package com.mapbox.mapboxsdk.maps.renderer.egl;

import android.opengl.GLSurfaceView.EGLWindowSurfaceFactory;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

public class EGLWindowSurfaceFactory implements GLSurfaceView.EGLWindowSurfaceFactory {
    @Override  // android.opengl.GLSurfaceView$EGLWindowSurfaceFactory
    public EGLSurface createWindowSurface(EGL10 eGL100, EGLDisplay eGLDisplay0, EGLConfig eGLConfig0, Object object0) {
    }

    @Override  // android.opengl.GLSurfaceView$EGLWindowSurfaceFactory
    public void destroySurface(EGL10 eGL100, EGLDisplay eGLDisplay0, EGLSurface eGLSurface0) {
    }
}

