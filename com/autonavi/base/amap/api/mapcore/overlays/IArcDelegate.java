package com.autonavi.base.amap.api.mapcore.overlays;

import com.amap.api.maps.model.LatLng;
import com.autonavi.amap.mapcore.interfaces.IArc;

public interface IArcDelegate extends IArc, IOverlayDelegate {
    void setEnd(LatLng arg1);

    void setPassed(LatLng arg1);

    void setStart(LatLng arg1);
}

