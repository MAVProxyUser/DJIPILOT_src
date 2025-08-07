package com.autonavi.base.ae.gmap.gloverlay;

import android.util.SparseArray;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import java.util.ArrayList;
import java.util.List;

public class GLOverlayBundle {
    public static class GLAmapFocusHits {
        public long mHitedIndex;
        public long mHitedTimes;
        public long mOverlayHashCode;

        public GLAmapFocusHits() {
            this.mOverlayHashCode = 0L;
            this.mHitedIndex = 0L;
            this.mHitedTimes = 1000L;
        }
    }

    private int mEngineID;
    private long mNativeInstance;
    private final List mOverlayList;
    private SparseArray mTextureCaches;

    public GLOverlayBundle(int v, IAMapDelegate iAMapDelegate0) {
        this.mOverlayList = new ArrayList();
        this.mNativeInstance = 0L;
        this.mTextureCaches = new SparseArray();
        this.mEngineID = v;
        if(iAMapDelegate0 != null) {
            try {
                this.mNativeInstance = iAMapDelegate0.getGLMapEngine().getGlOverlayMgrPtr(this.mEngineID);
            }
            catch(Throwable unused_ex) {
            }
        }
    }

    public void addOverlay(BaseMapOverlay baseMapOverlay0) {
    }

    public boolean addOverlayTextureItem(int v, int v1, float f, float f1, int v2, int v3) {
    }

    public boolean addOverlayTextureItem(int v, int v1, int v2, int v3) {
    }

    public long checkSingleTapOnLine(int v, int v1) {
    }

    public long checkSingleTapOnPoint(int v, int v1) {
    }

    public void clearFocus() {
    }

    public void clearOverlayTexture() {
        SparseArray sparseArray0 = this.mTextureCaches;
        synchronized(sparseArray0) {
            this.mTextureCaches.clear();
            return;
        }
    }

    public boolean cotainsOverlay(BaseMapOverlay baseMapOverlay0) {
    }

    public BaseMapOverlay getOverlay(int v) {
    }

    public int getOverlayCount() {
    }

    public GLOverlayTexture getOverlayTextureItem(int v) {
    }

    private int getOverlyExType(BaseMapOverlay baseMapOverlay0) {
    }

    public static void intClr2PVRClr(float[] arr_f, int v) {
    }

    private static native void nativeAddGLOverlay(long arg0, long arg1, long arg2) {
    }

    private static native void nativeAddGLOverlayEx(long arg0, long arg1, long arg2, int arg3) {
    }

    private static native void nativeClearAllGLOverlay(long arg0, boolean arg1) {
    }

    private static native boolean nativeOnSingleTapLineOverlay(long arg0, int arg1, int arg2, long[] arg3) {
    }

    private static native boolean nativeOnSingleTapPointOverlay(long arg0, int arg1, int arg2, long[] arg3) {
    }

    private static native void nativeRemoveGLOverlay(long arg0, long arg1) {
    }

    private static native void nativeRemoveGLOverlayEx(long arg0, long arg1, int arg2) {
    }

    private static native void nativeSortAllGLOverlay(long arg0) {
    }

    public boolean onSingleTap(int v, int v1, int v2, int v3) {
    }

    boolean onSingleTapLines(int v, int v1, int v2) {
    }

    boolean onSingleTapPoints(int v, int v1, int v2) {
    }

    public void reculateRouteBoard(IAMapDelegate iAMapDelegate0) {
    }

    public void removeAll(boolean z) {
    }

    public void removeOverlay(BaseMapOverlay baseMapOverlay0) {
        if(baseMapOverlay0 == null) {
            return;
        }
        long v = baseMapOverlay0.getGLOverlay().getNativeInstatnce();
        GLOverlayBundle.nativeRemoveGLOverlay(this.mNativeInstance, v);
        baseMapOverlay0.getGLOverlay().mIsInBundle = false;
        List list0 = this.mOverlayList;
        synchronized(list0) {
            this.mOverlayList.remove(baseMapOverlay0);
            return;
        }
    }

    public void sortOverlay() {
    }
}

