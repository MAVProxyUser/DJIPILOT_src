package com.autonavi.base.amap.api.mapcore.infowindow;

import android.os.RemoteException;
import android.view.MotionEvent;
import com.amap.api.mapcore.util.ar;
import com.autonavi.base.amap.api.mapcore.BaseOverlayImp;

public interface IInfoWindowAction {
    void hideInfoWindow();

    boolean isInfoWindowShown();

    boolean onInfoWindowTap(MotionEvent arg1);

    void redrawInfoWindow();

    void setInfoWindowAdapterManager(ar arg1);

    void showInfoWindow(BaseOverlayImp arg1) throws RemoteException;
}

