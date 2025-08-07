package com.autonavi.amap.mapcore.interfaces;

import android.os.RemoteException;
import com.amap.api.maps.model.LatLng;
import java.util.List;

public interface IPolygon extends IOverlay {
    boolean contains(LatLng arg1) throws RemoteException;

    int getFillColor() throws RemoteException;

    List getHoleOptions() throws RemoteException;

    List getPoints() throws RemoteException;

    int getStrokeColor() throws RemoteException;

    float getStrokeWidth() throws RemoteException;

    void setFillColor(int arg1) throws RemoteException;

    void setHoleOptions(List arg1) throws RemoteException;

    void setPoints(List arg1) throws RemoteException;

    void setStrokeColor(int arg1) throws RemoteException;

    void setStrokeWidth(float arg1) throws RemoteException;
}

