package com.autonavi.amap.mapcore.interfaces;

import android.os.RemoteException;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.PolylineOptions;
import java.util.List;

public interface IPolyline extends IOverlay {
    int getColor() throws RemoteException;

    LatLng getNearestLatLng(LatLng arg1);

    PolylineOptions getOptions();

    List getPoints() throws RemoteException;

    float getShownRatio();

    float getWidth() throws RemoteException;

    boolean isDottedLine();

    boolean isGeodesic();

    void setColor(int arg1) throws RemoteException;

    void setCustemTextureIndex(List arg1);

    void setCustomTexture(BitmapDescriptor arg1);

    void setCustomTextureList(List arg1);

    void setDottedLine(boolean arg1);

    void setGeodesic(boolean arg1) throws RemoteException;

    void setOptions(PolylineOptions arg1);

    void setPoints(List arg1) throws RemoteException;

    void setShowRange(float arg1, float arg2);

    void setShownRatio(float arg1);

    void setTransparency(float arg1);

    void setWidth(float arg1) throws RemoteException;
}

