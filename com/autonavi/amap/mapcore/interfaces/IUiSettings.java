package com.autonavi.amap.mapcore.interfaces;

import android.os.RemoteException;

public interface IUiSettings {
    float getLogoMarginRate(int arg1) throws RemoteException;

    int getLogoPosition() throws RemoteException;

    int getZoomPosition() throws RemoteException;

    boolean isCompassEnabled() throws RemoteException;

    boolean isGestureScaleByMapCenter() throws RemoteException;

    boolean isIndoorSwitchEnabled() throws RemoteException;

    boolean isLogoEnable();

    boolean isMyLocationButtonEnabled() throws RemoteException;

    boolean isRotateGesturesEnabled() throws RemoteException;

    boolean isScaleControlsEnabled() throws RemoteException;

    boolean isScrollGesturesEnabled() throws RemoteException;

    boolean isTiltGesturesEnabled() throws RemoteException;

    boolean isZoomControlsEnabled() throws RemoteException;

    boolean isZoomGesturesEnabled() throws RemoteException;

    boolean isZoomInByScreenCenter() throws RemoteException;

    void requestRefreshLogo();

    void setAllGesturesEnabled(boolean arg1) throws RemoteException;

    void setCompassEnabled(boolean arg1) throws RemoteException;

    void setGestureScaleByMapCenter(boolean arg1) throws RemoteException;

    void setIndoorSwitchEnabled(boolean arg1) throws RemoteException;

    void setLogoBottomMargin(int arg1) throws RemoteException;

    void setLogoEnable(boolean arg1);

    void setLogoLeftMargin(int arg1) throws RemoteException;

    void setLogoMarginRate(int arg1, float arg2) throws RemoteException;

    void setLogoPosition(int arg1) throws RemoteException;

    void setMyLocationButtonEnabled(boolean arg1) throws RemoteException;

    void setRotateGesturesEnabled(boolean arg1) throws RemoteException;

    void setScaleControlsEnabled(boolean arg1) throws RemoteException;

    void setScrollGesturesEnabled(boolean arg1) throws RemoteException;

    void setTiltGesturesEnabled(boolean arg1) throws RemoteException;

    void setZoomControlsEnabled(boolean arg1) throws RemoteException;

    void setZoomGesturesEnabled(boolean arg1) throws RemoteException;

    void setZoomInByScreenCenter(boolean arg1) throws RemoteException;

    void setZoomPosition(int arg1) throws RemoteException;
}

