package com.autonavi.amap.mapcore.interfaces;

import android.os.RemoteException;
import com.amap.api.maps.model.MultiPointItem;
import com.autonavi.amap.mapcore.IPoint;
import java.util.List;

public interface IMultiPointOverlay {
    void addItem(MultiPointItem arg1);

    void addItems(List arg1);

    void destroy(boolean arg1);

    String getId() throws RemoteException;

    MultiPointItem onClick(IPoint arg1);

    void remove(boolean arg1);

    void setAnchor(float arg1, float arg2);

    void setVisible(boolean arg1);
}

