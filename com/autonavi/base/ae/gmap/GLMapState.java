package com.autonavi.base.ae.gmap;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import com.autonavi.amap.api.mapcore.IGLMapState;
import com.autonavi.amap.mapcore.DPoint;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.base.amap.mapcore.FPoint;

public class GLMapState implements IGLMapState {
    private boolean isNewInstance;
    private long nativeEngineInstance;
    private long nativeStateInstance;

    public GLMapState(int v, long v1) {
    }

    public GLMapState(long v, long v1) {
    }

    public static float calMapZoomScalefactor(int v, int v1, int v2) {
    }

    public static void geo2LonLat(int v, int v1, DPoint dPoint0) {
    }

    @Override  // com.autonavi.amap.api.mapcore.IGLMapState
    public float getCameraDegree() {
    }

    public float getGLUnitWithWin(int v) {
    }

    @Override  // com.autonavi.amap.api.mapcore.IGLMapState
    public float getMapAngle() {
    }

    @Override  // com.autonavi.amap.api.mapcore.IGLMapState
    public DPoint getMapGeoCenter() {
    }

    @Override  // com.autonavi.amap.api.mapcore.IGLMapState
    public void getMapGeoCenter(IPoint iPoint0) {
    }

    public double getMapGeoCenterX() {
    }

    public double getMapGeoCenterY() {
    }

    public float getMapLenWithWin(int v) {
    }

    @Override  // com.autonavi.amap.api.mapcore.IGLMapState
    public float getMapZoomer() {
    }

    public long getNativeInstance() {
    }

    public void getPixel20Bound(Rect rect0, int v, int v1) {
        long v2 = this.nativeStateInstance;
        if(v2 != 0L) {
            GLMapState.nativeGetPixel20Bound(v2, rect0, v, v1);
        }
    }

    public void getProjectionMatrix(float[] arr_f) {
    }

    public float getSkyHeight() {
    }

    public void getViewMatrix(float[] arr_f) {
    }

    public static void lonlat2Geo(double f, double f1, IPoint iPoint0) {
    }

    public static native float nativeCalMapZoomScalefactor(int arg0, int arg1, float arg2) {
    }

    public static native float nativeGetCameraDegree(long arg0) {
    }

    public static native float nativeGetGLUnitWithWin(long arg0, int arg1) {
    }

    public static native float nativeGetMapAngle(long arg0) {
    }

    public static native void nativeGetMapCenter(long arg0, Point arg1) {
    }

    public static native double nativeGetMapCenterXDouble(long arg0) {
    }

    public static native double nativeGetMapCenterYDouble(long arg0) {
    }

    public static native float nativeGetMapZoomer(long arg0) {
    }

    public static native void nativeGetPixel20Bound(long arg0, Rect arg1, int arg2, int arg3) {
    }

    public static native void nativeGetProjectionMatrix(long arg0, float[] arg1) {
    }

    public static native float nativeGetSkyHeight(long arg0) {
    }

    public static native void nativeGetViewMatrix(long arg0, float[] arg1) {
    }

    public static native long nativeNewInstance(int arg0, long arg1) {
    }

    public static native void nativeP20ToScreenPoint(long arg0, int arg1, int arg2, int arg3, PointF arg4) {
    }

    public static native void nativeRecalculate(long arg0) {
    }

    public static native void nativeScreenToP20Point(long arg0, float arg1, float arg2, Point arg3) {
    }

    public static native void nativeSetCameraDegree(long arg0, float arg1) {
    }

    public static native void nativeSetMapAngle(long arg0, float arg1) {
    }

    public static native void nativeSetMapCenter(long arg0, double arg1, double arg2) {
    }

    private static native void nativeSetMapState(int arg0, long arg1, long arg2) {
    }

    public static native void nativeSetMapZoomer(long arg0, float arg1) {
    }

    public static native void nativeStateDestroy(long arg0) {
    }

    public void p20ToScreenPoint(int v, int v1, FPoint fPoint0) {
    }

    @Override  // com.autonavi.amap.api.mapcore.IGLMapState
    public void recalculate() {
        long v = this.nativeStateInstance;
        if(v != 0L) {
            GLMapState.nativeRecalculate(v);
        }
    }

    @Override  // com.autonavi.amap.api.mapcore.IGLMapState
    public void recycle() {
        long v = this.nativeStateInstance;
        if(v != 0L && (this.isNewInstance)) {
            GLMapState.nativeStateDestroy(v);
        }
        this.nativeStateInstance = 0L;
    }

    public void reset() {
    }

    @Override  // com.autonavi.amap.api.mapcore.IGLMapState
    public void screenToP20Point(int v, int v1, Point point0) {
    }

    @Override  // com.autonavi.amap.api.mapcore.IGLMapState
    public void setCameraDegree(float f) {
    }

    @Override  // com.autonavi.amap.api.mapcore.IGLMapState
    public void setMapAngle(float f) {
    }

    @Override  // com.autonavi.amap.api.mapcore.IGLMapState
    public void setMapGeoCenter(double f, double f1) {
    }

    @Override  // com.autonavi.amap.api.mapcore.IGLMapState
    public void setMapZoomer(float f) {
    }

    public void setNativeMapengineState(int v, long v1) {
        if(v1 != 0L) {
            long v2 = this.nativeStateInstance;
            if(v2 != 0L) {
                this.nativeEngineInstance = v1;
                GLMapState.nativeSetMapState(v, v1, v2);
            }
        }
    }

    @Override
    public String toString() {
        return "instance: " + this.nativeStateInstance + " center: " + this.getMapGeoCenter().x + " , " + this.getMapGeoCenter().y + " bearing:" + this.getCameraDegree() + "  tilt:" + this.getMapAngle() + "  zoom:" + this.getMapZoomer() + "  ";
    }
}

