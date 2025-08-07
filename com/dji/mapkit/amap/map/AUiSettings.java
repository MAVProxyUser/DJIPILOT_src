package com.dji.mapkit.amap.map;

import com.amap.api.maps.UiSettings;
import com.dji.mapkit.core.maps.DJIUiSettings;

public class AUiSettings implements DJIUiSettings {
    UiSettings gSb;

    public AUiSettings(UiSettings uiSettings0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIUiSettings
    public void lB(boolean z) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIUiSettings
    public void lC(boolean z) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIUiSettings
    public void lD(boolean z) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIUiSettings
    public void lE(boolean z) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIUiSettings
    public void setCompassEnabled(boolean z) {
        this.gSb.setCompassEnabled(z);
    }

    @Override  // com.dji.mapkit.core.maps.DJIUiSettings
    public void setLogoEnable(boolean z) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIUiSettings
    public void setMyLocationButtonEnabled(boolean z) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIUiSettings
    public void setScaleControlsEnabled(boolean z) {
        this.gSb.setScaleControlsEnabled(z);
    }

    @Override  // com.dji.mapkit.core.maps.DJIUiSettings
    public void setZoomControlsEnabled(boolean z) {
    }
}

