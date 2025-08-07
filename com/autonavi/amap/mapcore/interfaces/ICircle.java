package com.autonavi.amap.mapcore.interfaces;

import android.os.RemoteException;
import com.amap.api.maps.model.LatLng;
import java.util.List;

public interface ICircle extends IOverlay {
    boolean contains(LatLng arg1) throws RemoteException;

    LatLng getCenter() throws RemoteException;

    int getDottedLineType();

    int getFillColor() throws RemoteException;

    List getHoleOptions() throws RemoteException;

    double getRadius() throws RemoteException;

    int getStrokeColor() throws RemoteException;

    float getStrokeWidth() throws RemoteException;

    void setCenter(LatLng arg1) throws RemoteException;

    void setDottedLineType(int arg1);

    void setFillColor(int arg1) throws RemoteException;

    void setHoleOptions(List arg1) throws RemoteException;

    void setRadius(double arg1) throws RemoteException;

    void setStrokeColor(int arg1) throws RemoteException;

    void setStrokeWidth(float arg1) throws RemoteException;
}

