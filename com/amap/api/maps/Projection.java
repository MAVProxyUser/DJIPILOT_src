package com.amap.api.maps;

import android.graphics.Point;
import android.graphics.PointF;
import com.amap.api.maps.model.AMapCameraInfo;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.LatLngBounds;
import com.amap.api.maps.model.TileProjection;
import com.amap.api.maps.model.VisibleRegion;
import com.autonavi.amap.mapcore.interfaces.IProjection;

public class Projection {
    private final IProjection a;

    public Projection(IProjection iProjection0) {
    }

    public TileProjection fromBoundsToTile(LatLngBounds latLngBounds0, int v, int v1) {
    }

    public LatLng fromScreenLocation(Point point0) {
    }

    public AMapCameraInfo getCameraInfo() {
    }

    public LatLngBounds getMapBounds(LatLng latLng0, float f) {
    }

    public VisibleRegion getVisibleRegion() {
        try {
            return this.a.getVisibleRegion();
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return null;
        }
    }

    public PointF toMapLocation(LatLng latLng0) {
    }

    public PointF toOpenGLLocation(LatLng latLng0) {
    }

    public float toOpenGLWidth(int v) {
        try {
            return this.a.toMapLenWithWin(v);
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return 0.0f;
        }
    }

    public Point toScreenLocation(LatLng latLng0) {
    }
}

