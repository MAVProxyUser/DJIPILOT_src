package com.mapbox.mapboxsdk.maps.renderer.egl;

import java.io.IOException;
import java.io.Writer;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGL11;
import javax.microedition.khronos.egl.EGL;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

public class EGLLogWrapper implements EGL11 {
    private EGL10 ikT;
    private Writer ikU;
    private boolean ikV;
    private boolean ikW;
    private int ikX;

    public EGLLogWrapper(EGL eGL0, int v, Writer writer0) {
    }

    private void BL(int v) {
        this.qI(Integer.toString(v));
    }

    private static String BM(int v) {
        return "0x" + Integer.toHexString(v);
    }

    private void Kkkkkk(String s, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Object[] arr_object) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Object object0) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int[] arr_v, int v1) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Object[] arr_object, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, EGLContext eGLContext0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, EGLDisplay eGLDisplay0) {
        if(eGLDisplay0 == EGL10.EGL_DEFAULT_DISPLAY) {
            this.Zzzzzz(s, "EGL10.EGL_DEFAULT_DISPLAY");
            return;
        }
        if(eGLDisplay0 == EGLLogWrapper.EGL_NO_DISPLAY) {
            this.Zzzzzz(s, "EGL10.EGL_NO_DISPLAY");
            return;
        }
        this.Zzzzzz(s, this.toString(eGLDisplay0));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, EGLSurface eGLSurface0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int[] arr_v) {
    }

    private void Zzzzzz(String s, String s1) {
    }

    private void checkError() {
    }

    @Override  // javax.microedition.khronos.egl.EGL10
    public boolean eglChooseConfig(EGLDisplay eGLDisplay0, int[] arr_v, EGLConfig[] arr_eGLConfig, int v, int[] arr_v1) {
    }

    @Override  // javax.microedition.khronos.egl.EGL10
    public boolean eglCopyBuffers(EGLDisplay eGLDisplay0, EGLSurface eGLSurface0, Object object0) {
        this.qH("eglCopyBuffers");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("display", eGLDisplay0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("surface", eGLSurface0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("native_pixmap", object0);
        this.end();
        boolean z = this.ikT.eglCopyBuffers(eGLDisplay0, eGLSurface0, object0);
        this.on(z);
        this.checkError();
        return z;
    }

    @Override  // javax.microedition.khronos.egl.EGL10
    public EGLContext eglCreateContext(EGLDisplay eGLDisplay0, EGLConfig eGLConfig0, EGLContext eGLContext0, int[] arr_v) {
    }

    @Override  // javax.microedition.khronos.egl.EGL10
    public EGLSurface eglCreatePbufferSurface(EGLDisplay eGLDisplay0, EGLConfig eGLConfig0, int[] arr_v) {
    }

    @Override  // javax.microedition.khronos.egl.EGL10
    public EGLSurface eglCreatePixmapSurface(EGLDisplay eGLDisplay0, EGLConfig eGLConfig0, Object object0, int[] arr_v) {
    }

    @Override  // javax.microedition.khronos.egl.EGL10
    public EGLSurface eglCreateWindowSurface(EGLDisplay eGLDisplay0, EGLConfig eGLConfig0, Object object0, int[] arr_v) {
    }

    @Override  // javax.microedition.khronos.egl.EGL10
    public boolean eglDestroyContext(EGLDisplay eGLDisplay0, EGLContext eGLContext0) {
        this.qH("eglDestroyContext");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("display", eGLDisplay0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("context", eGLContext0);
        this.end();
        boolean z = this.ikT.eglDestroyContext(eGLDisplay0, eGLContext0);
        this.on(z);
        this.checkError();
        return z;
    }

    @Override  // javax.microedition.khronos.egl.EGL10
    public boolean eglDestroySurface(EGLDisplay eGLDisplay0, EGLSurface eGLSurface0) {
    }

    @Override  // javax.microedition.khronos.egl.EGL10
    public boolean eglGetConfigAttrib(EGLDisplay eGLDisplay0, EGLConfig eGLConfig0, int v, int[] arr_v) {
    }

    @Override  // javax.microedition.khronos.egl.EGL10
    public boolean eglGetConfigs(EGLDisplay eGLDisplay0, EGLConfig[] arr_eGLConfig, int v, int[] arr_v) {
        this.qH("eglGetConfigs");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("display", eGLDisplay0);
        this.Kkkkkk("config_size", v);
        this.end();
        boolean z = this.ikT.eglGetConfigs(eGLDisplay0, arr_eGLConfig, v, arr_v);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww("configs", arr_eGLConfig);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("num_config", arr_v);
        this.on(z);
        this.checkError();
        return z;
    }

    @Override  // javax.microedition.khronos.egl.EGL10
    public EGLContext eglGetCurrentContext() {
    }

    @Override  // javax.microedition.khronos.egl.EGL10
    public EGLDisplay eglGetCurrentDisplay() {
    }

    @Override  // javax.microedition.khronos.egl.EGL10
    public EGLSurface eglGetCurrentSurface(int v) {
    }

    @Override  // javax.microedition.khronos.egl.EGL10
    public EGLDisplay eglGetDisplay(Object object0) {
    }

    @Override  // javax.microedition.khronos.egl.EGL10
    public int eglGetError() {
        this.qH("eglGetError");
        this.end();
        int v = this.ikT.eglGetError();
        this.qI(EGLLogWrapper.getErrorString(v));
        return v;
    }

    @Override  // javax.microedition.khronos.egl.EGL10
    public boolean eglInitialize(EGLDisplay eGLDisplay0, int[] arr_v) {
        this.qH("eglInitialize");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("display", eGLDisplay0);
        this.end();
        boolean z = this.ikT.eglInitialize(eGLDisplay0, arr_v);
        this.on(z);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("major_minor", arr_v);
        this.checkError();
        return z;
    }

    @Override  // javax.microedition.khronos.egl.EGL10
    public boolean eglMakeCurrent(EGLDisplay eGLDisplay0, EGLSurface eGLSurface0, EGLSurface eGLSurface1, EGLContext eGLContext0) {
        this.qH("eglMakeCurrent");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("display", eGLDisplay0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("draw", eGLSurface0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("read", eGLSurface1);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("context", eGLContext0);
        this.end();
        boolean z = this.ikT.eglMakeCurrent(eGLDisplay0, eGLSurface0, eGLSurface1, eGLContext0);
        this.on(z);
        this.checkError();
        return z;
    }

    @Override  // javax.microedition.khronos.egl.EGL10
    public boolean eglQueryContext(EGLDisplay eGLDisplay0, EGLContext eGLContext0, int v, int[] arr_v) {
    }

    @Override  // javax.microedition.khronos.egl.EGL10
    public String eglQueryString(EGLDisplay eGLDisplay0, int v) {
    }

    @Override  // javax.microedition.khronos.egl.EGL10
    public boolean eglQuerySurface(EGLDisplay eGLDisplay0, EGLSurface eGLSurface0, int v, int[] arr_v) {
    }

    @Override  // javax.microedition.khronos.egl.EGL10
    public boolean eglSwapBuffers(EGLDisplay eGLDisplay0, EGLSurface eGLSurface0) {
    }

    @Override  // javax.microedition.khronos.egl.EGL10
    public boolean eglTerminate(EGLDisplay eGLDisplay0) {
    }

    @Override  // javax.microedition.khronos.egl.EGL10
    public boolean eglWaitGL() {
        this.qH("eglWaitGL");
        this.end();
        boolean z = this.ikT.eglWaitGL();
        this.on(z);
        this.checkError();
        return z;
    }

    @Override  // javax.microedition.khronos.egl.EGL10
    public boolean eglWaitNative(int v, Object object0) {
    }

    private void en(Object object0) {
    }

    private void end() {
    }

    private void flush() {
        try {
            this.ikU.flush();
        }
        catch(IOException unused_ex) {
            this.ikU = null;
        }
    }

    public static String getErrorString(int v) {
    }

    private void log(String s) {
        try {
            this.ikU.write(s);
        }
        catch(IOException unused_ex) {
        }
    }

    private void on(boolean z) {
    }

    private void qG(String s) {
    }

    private void qH(String s) {
    }

    private void qI(String s) {
    }

    private String toString(Object object0) {
    }
}

