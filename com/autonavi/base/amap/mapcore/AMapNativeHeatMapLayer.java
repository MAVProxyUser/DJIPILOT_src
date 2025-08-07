package com.autonavi.base.amap.mapcore;

public class AMapNativeHeatMapLayer {
    public static native long nativeCreate() {
    }

    public static native long nativeDestroy(long arg0) {
    }

    public static native Object nativeGetHeatMapItem(long arg0, double arg1, double arg2) {
    }

    public static native void nativeRender(long arg0, float[] arg1, float[] arg2, int arg3, int arg4, float arg5) {
    }

    public static native void nativeSetGLShaderManager(long arg0, long arg1) {
    }

    public static native void nativeSetOptions(long arg0, double[] arg1, int arg2, float arg3, int[] arg4, float[] arg5, float arg6, float arg7, float arg8, float arg9, int arg10, double arg11) {
    }
}

