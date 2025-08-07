package com.autonavi.amap.mapcore.interfaces;

import com.amap.api.maps.model.HeatMapItem;
import com.amap.api.maps.model.HeatMapLayerOptions;
import com.amap.api.maps.model.LatLng;

public interface IHeatMapLayer extends IOverlay {
    HeatMapItem getHeatMapItem(LatLng arg1);

    HeatMapLayerOptions getOptions();

    void setOptions(HeatMapLayerOptions arg1);
}

