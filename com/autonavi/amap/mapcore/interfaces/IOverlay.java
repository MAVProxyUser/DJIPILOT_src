package com.autonavi.amap.mapcore.interfaces;

import android.os.RemoteException;

public interface IOverlay {
    void destroy();

    boolean equalsRemote(IOverlay arg1) throws RemoteException;

    String getId() throws RemoteException;

    float getZIndex() throws RemoteException;

    int hashCodeRemote() throws RemoteException;

    boolean isAboveMaskLayer();

    boolean isVisible() throws RemoteException;

    void remove() throws RemoteException;

    void setAboveMaskLayer(boolean arg1);

    void setVisible(boolean arg1) throws RemoteException;

    void setZIndex(float arg1) throws RemoteException;
}

