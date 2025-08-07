package com.autonavi.amap.mapcore.interfaces;

import android.graphics.Point;
import android.graphics.PointF;
import android.os.RemoteException;
import com.amap.api.maps.model.AMapCameraInfo;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.LatLngBounds;
import com.amap.api.maps.model.TileProjection;
import com.amap.api.maps.model.VisibleRegion;

public interface IProjection {
    TileProjection fromBoundsToTile(LatLngBounds arg1, int arg2, int arg3) throws RemoteException;

    LatLng fromScreenLocation(Point arg1) throws RemoteException;

    AMapCameraInfo getCameraInfo();

    LatLngBounds getMapBounds(LatLng arg1, float arg2) throws RemoteException;

    VisibleRegion getVisibleRegion() throws RemoteException;

    float toMapLenWithWin(int arg1) throws RemoteException;

    PointF toMapLocation(LatLng arg1) throws RemoteException;

    Point toScreenLocation(LatLng arg1) throws RemoteException;
}

