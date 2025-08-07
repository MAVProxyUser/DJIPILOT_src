package com.mapbox.mapboxsdk.maps.renderer.egl;

import android.opengl.GLSurfaceView.EGLContextFactory;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;

public class EGLContextFactory implements GLSurfaceView.EGLContextFactory {
    @Override  // android.opengl.GLSurfaceView$EGLContextFactory
    public EGLContext createContext(EGL10 eGL100, EGLDisplay eGLDisplay0, EGLConfig eGLConfig0) {
    }

    @Override  // android.opengl.GLSurfaceView$EGLContextFactory
    public void destroyContext(EGL10 eGL100, EGLDisplay eGLDisplay0, EGLContext eGLContext0) {
    }
}

