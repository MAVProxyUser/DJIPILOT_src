package com.autonavi.amap.mapcore.interfaces;

import android.os.RemoteException;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.LatLngBounds;

public interface IGroundOverlay extends IOverlay {
    float getBearing() throws RemoteException;

    LatLngBounds getBounds() throws RemoteException;

    float getHeight() throws RemoteException;

    LatLng getPosition() throws RemoteException;

    float getTransparency() throws RemoteException;

    float getWidth() throws RemoteException;

    void setBearing(float arg1) throws RemoteException;

    void setDimensions(float arg1) throws RemoteException;

    void setDimensions(float arg1, float arg2) throws RemoteException;

    void setImage(BitmapDescriptor arg1) throws RemoteException;

    void setPosition(LatLng arg1) throws RemoteException;

    void setPositionFromBounds(LatLngBounds arg1) throws RemoteException;

    void setTransparency(float arg1) throws RemoteException;
}

