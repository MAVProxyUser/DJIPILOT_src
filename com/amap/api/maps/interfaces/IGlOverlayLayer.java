package com.amap.api.maps.interfaces;

import android.os.RemoteException;
import com.amap.api.maps.model.CircleOptions;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.PolygonOptions;
import com.amap.api.maps.model.PolylineOptions;

public interface IGlOverlayLayer {
    boolean IsCircleContainPoint(CircleOptions arg1, LatLng arg2);

    boolean IsPolygonContainsPoint(PolygonOptions arg1, LatLng arg2);

    int getCurrentParticleNum(String arg1);

    LatLng getNearestLatLng(PolylineOptions arg1, LatLng arg2);

    void prepareIcon(Object arg1);

    void processCircleHoleOption(CircleOptions arg1);

    void processPolygonHoleOption(PolygonOptions arg1);

    boolean removeOverlay(String arg1) throws RemoteException;

    void updateOption(String arg1, Object arg2);
}

