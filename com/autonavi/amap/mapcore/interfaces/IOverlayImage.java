package com.autonavi.amap.mapcore.interfaces;

import android.os.RemoteException;
import com.amap.api.maps.model.LatLng;

public interface IOverlayImage {
    void destroy(boolean arg1);

    boolean equalsRemote(IOverlayImage arg1) throws RemoteException;

    float getAnchorU();

    float getAnchorV();

    String getId() throws RemoteException;

    Object getObject();

    LatLng getPosition() throws RemoteException;

    float getRotateAngle();

    float getZIndex();

    int hashCodeRemote();

    boolean isVisible() throws RemoteException;

    boolean remove() throws RemoteException;

    void setAnchor(float arg1, float arg2) throws RemoteException;

    void setObject(Object arg1);

    void setPosition(LatLng arg1) throws RemoteException;

    void setRotateAngle(float arg1) throws RemoteException;

    void setVisible(boolean arg1) throws RemoteException;

    void setZIndex(float arg1);
}

