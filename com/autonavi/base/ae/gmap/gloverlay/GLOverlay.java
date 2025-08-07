package com.autonavi.base.ae.gmap.gloverlay;

import com.autonavi.base.amap.api.mapcore.IAMapDelegate;

public abstract class GLOverlay {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class EAMapOverlayTpye extends Enum {
        private static final EAMapOverlayTpye[] $VALUES;
        public static final enum EAMapOverlayTpye AMAPOVERLAY_ARC;
        public static final enum EAMapOverlayTpye AMAPOVERLAY_ARROW;
        public static final enum EAMapOverlayTpye AMAPOVERLAY_GROUP;
        public static final enum EAMapOverlayTpye AMAPOVERLAY_MODEL;
        public static final enum EAMapOverlayTpye AMAPOVERLAY_PLANE;
        public static final enum EAMapOverlayTpye AMAPOVERLAY_POINT;
        public static final enum EAMapOverlayTpye AMAPOVERLAY_POLYGON;
        public static final enum EAMapOverlayTpye AMAPOVERLAY_POLYLINE;
        public static final enum EAMapOverlayTpye AMAPOVERLAY_VECTOR;

        static {
            EAMapOverlayTpye.AMAPOVERLAY_POINT = new EAMapOverlayTpye("AMAPOVERLAY_POINT", 0);
            EAMapOverlayTpye.AMAPOVERLAY_POLYLINE = new EAMapOverlayTpye("AMAPOVERLAY_POLYLINE", 1);
            EAMapOverlayTpye.AMAPOVERLAY_POLYGON = new EAMapOverlayTpye("AMAPOVERLAY_POLYGON", 2);
            EAMapOverlayTpye.AMAPOVERLAY_ARC = new EAMapOverlayTpye("AMAPOVERLAY_ARC", 3);
            EAMapOverlayTpye.AMAPOVERLAY_ARROW = new EAMapOverlayTpye("AMAPOVERLAY_ARROW", 4);
            EAMapOverlayTpye.AMAPOVERLAY_VECTOR = new EAMapOverlayTpye("AMAPOVERLAY_VECTOR", 5);
            EAMapOverlayTpye.AMAPOVERLAY_GROUP = new EAMapOverlayTpye("AMAPOVERLAY_GROUP", 6);
            EAMapOverlayTpye.AMAPOVERLAY_MODEL = new EAMapOverlayTpye("AMAPOVERLAY_MODEL", 7);
            EAMapOverlayTpye.AMAPOVERLAY_PLANE = new EAMapOverlayTpye("AMAPOVERLAY_PLANE", 8);
            EAMapOverlayTpye.$VALUES = new EAMapOverlayTpye[]{EAMapOverlayTpye.AMAPOVERLAY_POINT, EAMapOverlayTpye.AMAPOVERLAY_POLYLINE, EAMapOverlayTpye.AMAPOVERLAY_POLYGON, EAMapOverlayTpye.AMAPOVERLAY_ARC, EAMapOverlayTpye.AMAPOVERLAY_ARROW, EAMapOverlayTpye.AMAPOVERLAY_VECTOR, EAMapOverlayTpye.AMAPOVERLAY_GROUP, EAMapOverlayTpye.AMAPOVERLAY_MODEL, EAMapOverlayTpye.AMAPOVERLAY_PLANE};
        }

        private EAMapOverlayTpye(String s, int v) {
            super(s, v);
        }

        public static EAMapOverlayTpye valueOf(String s) {
            return (EAMapOverlayTpye)Enum.valueOf(EAMapOverlayTpye.class, s);
        }

        public static EAMapOverlayTpye[] values() {
        }
    }

    protected boolean isNightStyle;
    protected int mCode;
    protected int mEngineID;
    protected IAMapDelegate mGLMapView;
    boolean mIsInBundle;
    protected int mItemPriority;
    protected long mNativeInstance;

    public GLOverlay(int v, IAMapDelegate iAMapDelegate0, int v1) {
        this.isNightStyle = false;
        this.mIsInBundle = false;
        this.mNativeInstance = 0L;
        this.mItemPriority = 0;
        this.mEngineID = v;
        this.mGLMapView = iAMapDelegate0;
        this.mCode = v1;
        this.mNativeInstance = 0L;
        this.mItemPriority = 0;
    }

    public void clearFocus() {
    }

    public int getCode() {
    }

    public boolean getIsInBundle() {
    }

    public long getNativeInstatnce() {
    }

    public int getOverlayPriority() {
        return GLOverlay.nativeGetOverlayPriority(this.mNativeInstance);
    }

    public int getSize() {
    }

    public int getSubType() {
    }

    public int getType() {
    }

    public boolean isClickable() {
    }

    public boolean isVisible() {
    }

    private static native int nativeGetCount(long arg0) {
    }

    private static native int nativeGetOverlayPriority(long arg0) {
    }

    private static native int nativeGetSubType(long arg0) {
    }

    private static native int nativeGetType(long arg0) {
    }

    private static native boolean nativeIsClickable(long arg0) {
    }

    private static native boolean nativeIsVisible(long arg0) {
    }

    private static native void nativeRemoveAll(long arg0) {
    }

    private static native void nativeRemoveItem(long arg0, int arg1) {
    }

    private static native void nativeSetClickable(long arg0, boolean arg1) {
    }

    private static native void nativeSetMaxDisplayLevel(long arg0, float arg1) {
    }

    private static native void nativeSetMinDisplayLevel(long arg0, float arg1) {
    }

    private static native void nativeSetOverlayItemPriority(long arg0, int arg1) {
    }

    private static native void nativeSetOverlayOnTop(long arg0, boolean arg1) {
    }

    private static native void nativeSetOverlayPriority(long arg0, int arg1) {
    }

    private static native void nativeSetShownMaxCount(long arg0, int arg1) {
    }

    protected static native void nativeSetVisible(long arg0, boolean arg1) {
    }

    void releaseInstance() {
        if(this.mNativeInstance != 0L) {
            this.mNativeInstance = 0L;
        }
    }

    public void removeAll() {
    }

    public void removeItem(int v) {
    }

    public void setClickable(boolean z) {
        long v = this.mNativeInstance;
        if(v == 0L) {
            return;
        }
        GLOverlay.nativeSetClickable(v, z);
    }

    public void setMaxCountShown(int v) {
    }

    public void setMaxDisplayLevel(float f) {
    }

    public void setMinDisplayLevel(float f) {
    }

    public void setOverlayItemPriority(int v) {
    }

    public void setOverlayOnTop(boolean z) {
    }

    public void setOverlayPriority(int v) {
    }

    public void setVisible(boolean z) {
        long v = this.mNativeInstance;
        if(v == 0L) {
            return;
        }
        GLOverlay.nativeSetVisible(v, z);
    }

    public void useNightStyle(boolean z) {
    }
}

