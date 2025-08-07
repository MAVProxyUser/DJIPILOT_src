package com.autonavi.base.amap.api.mapcore.overlays;

import android.os.RemoteException;
import com.autonavi.amap.mapcore.interfaces.IPolygon;
import java.util.List;

public interface IPolygonDelegate extends IPolygon, IOverlayDelegate {
    List getHoles();

    boolean isGeodesic();

    void setGeodesic(boolean arg1);

    void setHoles(List arg1) throws RemoteException;
}

