package com.autonavi.amap.mapcore.interfaces;

import android.os.RemoteException;
import java.util.List;

public interface INavigateArrow extends IOverlay {
    List getPoints() throws RemoteException;

    int getSideColor() throws RemoteException;

    int getTopColor() throws RemoteException;

    float getWidth() throws RemoteException;

    boolean is3DModel();

    void set3DModel(boolean arg1);

    void setPoints(List arg1) throws RemoteException;

    void setSideColor(int arg1) throws RemoteException;

    void setTopColor(int arg1) throws RemoteException;

    void setWidth(float arg1) throws RemoteException;
}

