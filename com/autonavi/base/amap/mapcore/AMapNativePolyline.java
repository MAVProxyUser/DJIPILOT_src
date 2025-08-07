package com.autonavi.base.amap.mapcore;

public class AMapNativePolyline {
    public static native long nativeCreate() {
    }

    public static native long nativeDestroy(long arg0) {
    }

    public static native void nativeDrawLineByTextureID(long arg0, float[] arg1, int arg2, float arg3, int arg4, float arg5, float arg6, float arg7, float arg8, float arg9, boolean arg10, boolean arg11, boolean arg12, float[] arg13, int arg14, int arg15) {
    }

    public static native void nativeSetGLShaderManager(long arg0, long arg1) {
    }
}

