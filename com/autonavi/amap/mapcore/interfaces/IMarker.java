package com.autonavi.amap.mapcore.interfaces;

import android.os.RemoteException;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.animation.Animation.AnimationListener;
import com.amap.api.maps.model.animation.Animation;
import com.autonavi.amap.mapcore.IPoint;
import java.util.ArrayList;

public interface IMarker extends IOverlayImage {
    IPoint getGeoPoint();

    IMarkerAction getIMarkerAction();

    ArrayList getIcons() throws RemoteException;

    int getPeriod() throws RemoteException;

    String getSnippet() throws RemoteException;

    String getTitle() throws RemoteException;

    void hideInfoWindow() throws RemoteException;

    boolean isDraggable();

    boolean isFlat();

    boolean isInfoWindowShown();

    boolean isPerspective() throws RemoteException;

    boolean isRemoved();

    void set2Top() throws RemoteException;

    void setAnimation(Animation arg1);

    void setAnimationListener(AnimationListener arg1);

    void setBelowMaskLayer(boolean arg1);

    void setDraggable(boolean arg1) throws RemoteException;

    void setFlat(boolean arg1) throws RemoteException;

    void setGeoPoint(IPoint arg1);

    void setIcon(BitmapDescriptor arg1) throws RemoteException;

    void setIcons(ArrayList arg1) throws RemoteException;

    void setPeriod(int arg1) throws RemoteException;

    void setPerspective(boolean arg1) throws RemoteException;

    void setPositionByPixels(int arg1, int arg2);

    void setSnippet(String arg1) throws RemoteException;

    void setTitle(String arg1) throws RemoteException;

    void showInfoWindow() throws RemoteException;

    boolean startAnimation();
}

