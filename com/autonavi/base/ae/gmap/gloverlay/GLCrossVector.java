package com.autonavi.base.ae.gmap.gloverlay;

import com.autonavi.ae.gmap.gloverlay.AVectorCrossAttr;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;

public class GLCrossVector extends GLOverlay {
    public GLCrossVector(int v, IAMapDelegate iAMapDelegate0, int v1) {
    }

    public void addVectorCar(int v, int v1, int v2) {
    }

    public int addVectorItem(AVectorCrossAttr aVectorCrossAttr0, byte[] arr_b, int v) {
        return aVectorCrossAttr0 == null || arr_b == null || v == 0 ? -1 : GLCrossVector.nativeAddVectorData(this.mNativeInstance, new int[]{aVectorCrossAttr0.stAreaRect.left, aVectorCrossAttr0.stAreaRect.top, aVectorCrossAttr0.stAreaRect.right, aVectorCrossAttr0.stAreaRect.bottom, aVectorCrossAttr0.stAreaColor, aVectorCrossAttr0.fArrowBorderWidth, aVectorCrossAttr0.stArrowBorderColor, aVectorCrossAttr0.fArrowLineWidth, aVectorCrossAttr0.stArrowLineColor, aVectorCrossAttr0.dayMode}, arr_b);
    }

    public void addVectorRemainDis(int v) {
    }

    public int getFBOTextureId() {
    }

    public void initFBOTexture(int v, int v1) {
    }

    private static native void nativeAddVectorCar(long arg0, int arg1, int arg2, int arg3) {
    }

    private static native int nativeAddVectorData(long arg0, int[] arg1, byte[] arg2) {
    }

    private static native int nativeGetFBOTextureId(long arg0) {
    }

    private static native void nativeInitFBOTexture(long arg0, int arg1, int arg2) {
    }

    private static native void nativeSetArrowResId(long arg0, boolean arg1, int arg2) {
    }

    private static native void nativeSetBackgroundResId(long arg0, int arg1) {
    }

    private static native void nativeSetCarResId(long arg0, int arg1) {
    }

    public void setArrowResId(boolean z, int v) {
    }

    public void setBackgroundResId(int v) {
        GLCrossVector.nativeSetBackgroundResId(this.mNativeInstance, v);
    }

    public void setCarResId(int v) {
    }

    public void setRoadResId(boolean z, int v) {
    }

    public void setSkyResId(boolean z, int v) {
    }
}

