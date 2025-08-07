package com.autonavi.base.amap.mapcore;

import com.amap.api.maps.model.BuildingOverlayOptions;

public class AMapNativeBuildingRenderer {
    public static native void addBuildingOptions(long arg0, BuildingOverlayOptions arg1) {
    }

    public static native void nativeClearBuildingOptions(long arg0) {
    }

    public static native long nativeCreate() {
    }

    public static native void nativeDestory(long arg0) {
    }

    public static native void nativeSetGLShaderManager(long arg0, long arg1) {
    }

    public static native void render(long arg0, float[] arg1, float[] arg2, int arg3, int arg4, float arg5, int[] arg6) {
    }

    public static native void setCurTileIDs(long arg0, int[] arg1) {
    }
}

