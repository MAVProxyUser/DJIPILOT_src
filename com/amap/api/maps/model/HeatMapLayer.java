package com.amap.api.maps.model;

import com.autonavi.amap.mapcore.interfaces.IHeatMapLayer;

public class HeatMapLayer {
    private IHeatMapLayer mHeatMapLayer;

    public HeatMapLayer(IHeatMapLayer iHeatMapLayer0) {
    }

    public void destroy() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public HeatMapItem getHeatMapItem(LatLng latLng0) {
    }

    public String getId() {
    }

    public HeatMapLayerOptions getOptions() {
    }

    public float getZIndex() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isVisible() {
        try {
            return this.mHeatMapLayer.isVisible();
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return false;
        }
    }

    public void setOptions(HeatMapLayerOptions heatMapLayerOptions0) {
    }

    public void setVisible(boolean z) {
    }

    public void setZIndex(float f) {
    }
}

