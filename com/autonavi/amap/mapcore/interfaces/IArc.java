package com.autonavi.amap.mapcore.interfaces;

import android.os.RemoteException;

public interface IArc extends IOverlay {
    int getStrokeColor() throws RemoteException;

    float getStrokeWidth() throws RemoteException;

    void setStrokeColor(int arg1) throws RemoteException;

    void setStrokeWidth(float arg1) throws RemoteException;
}

