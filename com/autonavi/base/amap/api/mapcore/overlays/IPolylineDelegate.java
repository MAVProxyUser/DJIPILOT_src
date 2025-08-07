package com.autonavi.base.amap.api.mapcore.overlays;

import com.amap.api.maps.model.LatLng;
import com.autonavi.amap.mapcore.interfaces.IPolyline;
import java.util.List;

public interface IPolylineDelegate extends IPolyline, IOverlayDelegate {
    boolean contains(LatLng arg1);

    void reLoadTexture();

    void setColorValues(List arg1);

    @Override  // com.autonavi.amap.mapcore.interfaces.IPolyline
    void setCustomTextureList(List arg1);

    void useGradient(boolean arg1);
}

