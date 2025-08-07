package com.autonavi.amap.mapcore;

import android.graphics.Point;
import com.amap.api.maps.AMap.CancelableCallback;
import com.amap.api.maps.model.CameraPosition;
import com.amap.api.maps.model.LatLngBounds;
import com.autonavi.amap.api.mapcore.IGLMapEngine;
import com.autonavi.amap.api.mapcore.IGLMapState;
import com.autonavi.amap.mapcore.interfaces.IMapConfig;

public abstract class AbstractCameraUpdateMessage {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Type extends Enum {
        private static final Type[] $VALUES;
        public static final enum Type changeBearing;
        public static final enum Type changeBearingGeoCenter;
        public static final enum Type changeCenter;
        public static final enum Type changeGeoCenterZoom;
        public static final enum Type changeGeoCenterZoomTiltBearing;
        public static final enum Type changeTilt;
        public static final enum Type newCameraPosition;
        public static final enum Type newLatLngBounds;
        public static final enum Type newLatLngBoundsWithSize;
        public static final enum Type none;
        public static final enum Type scrollBy;
        public static final enum Type zoomBy;
        public static final enum Type zoomIn;
        public static final enum Type zoomOut;
        public static final enum Type zoomTo;

        static {
        }

        private Type(String s, int v) {
            super(s, v);
        }

        public static Type valueOf(String s) {
            return (Type)Enum.valueOf(Type.class, s);
        }

        public static Type[] values() {
        }
    }

    public float amount;
    public int anchorX;
    public int anchorY;
    public float bearing;
    public LatLngBounds bounds;
    public CameraPosition cameraPosition;
    public float curZoolScale;
    public Point focus;
    public DPoint geoPoint;
    public int height;
    public boolean isChangeFinished;
    public boolean isUseAnchor;
    public CancelableCallback mCallback;
    public long mDuration;
    public IMapConfig mapConfig;
    public float maxZoomLevel;
    public float minZoomLevel;
    public Type nowType;
    public int paddingBottom;
    public int paddingLeft;
    public int paddingRight;
    public int paddingTop;
    public float tilt;
    public int width;
    public float xPixel;
    public float yPixel;
    public float zoom;

    protected void changeCenterByAnchor(IGLMapState iGLMapState0, DPoint dPoint0) {
    }

    protected void changeCenterByAnchor(IGLMapState iGLMapState0, DPoint dPoint0, int v, int v1) {
        iGLMapState0.recalculate();
        Point point0 = this.getAnchorGeoPoint(iGLMapState0, v, v1);
        DPoint dPoint1 = iGLMapState0.getMapGeoCenter();
        iGLMapState0.setMapGeoCenter(dPoint1.x + dPoint0.x - ((double)point0.x), dPoint1.y + dPoint0.y - ((double)point0.y));
    }

    public void generateMapAnimation(IGLMapEngine iGLMapEngine0) {
    }

    protected Point getAnchorGeoPoint(IGLMapState iGLMapState0, int v, int v1) {
    }

    public abstract void mergeCameraUpdateDelegate(AbstractCameraUpdateMessage arg1);

    protected void normalChange(IGLMapState iGLMapState0) {
    }

    public abstract void runCameraUpdate(IGLMapState arg1);
}

