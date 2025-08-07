package com.autonavi.base.ae.gmap.listener;

public interface AMapWidgetListener {
    void invalidateCompassView();

    void invalidateScaleView();

    void invalidateZoomController(float arg1);

    void setFrontViewVisibility(boolean arg1);
}

