package com.yalantis.ucrop.util;

import android.opengl.GLES10;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

public class EglUtils {
    private static final String TAG;

    public static int cMd() {
    }

    private static int cMe() {
    }

    private static int cMf() {
        EGL10 eGL100 = (EGL10)EGLContext.getEGL();
        EGLDisplay eGLDisplay0 = eGL100.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        eGL100.eglInitialize(eGLDisplay0, new int[2]);
        EGLConfig[] arr_eGLConfig = new EGLConfig[1];
        int[] arr_v = new int[1];
        eGL100.eglChooseConfig(eGLDisplay0, new int[]{0x303F, 0x308E, 0x3029, 0, 0x3033, 1, 0x3038}, arr_eGLConfig, 1, arr_v);
        if(arr_v[0] == 0) {
            return 0;
        }
        EGLConfig eGLConfig0 = arr_eGLConfig[0];
        EGLSurface eGLSurface0 = eGL100.eglCreatePbufferSurface(eGLDisplay0, eGLConfig0, new int[]{0x3057, 0x40, 0x3056, 0x40, 0x3038});
        EGLContext eGLContext0 = eGL100.eglCreateContext(eGLDisplay0, eGLConfig0, EGL10.EGL_NO_CONTEXT, new int[]{0x3098, 1, 0x3038});
        eGL100.eglMakeCurrent(eGLDisplay0, eGLSurface0, eGLSurface0, eGLContext0);
        int[] arr_v1 = new int[1];
        GLES10.glGetIntegerv(0xD33, arr_v1, 0);
        eGL100.eglMakeCurrent(eGLDisplay0, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_CONTEXT);
        eGL100.eglDestroySurface(eGLDisplay0, eGLSurface0);
        eGL100.eglDestroyContext(eGLDisplay0, eGLContext0);
        eGL100.eglTerminate(eGLDisplay0);
        return arr_v1[0];
    }
}

