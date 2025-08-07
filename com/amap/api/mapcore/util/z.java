package com.amap.api.mapcore.util;

import android.graphics.Point;
import android.graphics.PointF;
import android.os.RemoteException;
import com.amap.api.maps.model.AMapCameraInfo;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.LatLngBounds;
import com.amap.api.maps.model.TileProjection;
import com.amap.api.maps.model.VisibleRegion;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.api.mapcore.IProjectionDelegate;

class z implements IProjectionDelegate {
    private IAMapDelegate a;

    public z(IAMapDelegate iAMapDelegate0) {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IProjection
    public TileProjection fromBoundsToTile(LatLngBounds latLngBounds0, int v, int v1) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IProjection
    public LatLng fromScreenLocation(Point point0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IProjection
    public AMapCameraInfo getCameraInfo() {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IProjection
    public LatLngBounds getMapBounds(LatLng latLng0, float f) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IProjection
    public VisibleRegion getVisibleRegion() throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IProjection
    public float toMapLenWithWin(int v) {
        return v > 0 ? this.a.toMapLenWithWin(v) : 0.0f;
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IProjection
    public PointF toMapLocation(LatLng latLng0) throws RemoteException {
    }

    @Override  // com.autonavi.amap.mapcore.interfaces.IProjection
    public Point toScreenLocation(LatLng latLng0) throws RemoteException {
    }
}

