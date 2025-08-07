package com.dji.mapkit.map.mapbox;

import com.dji.mapkit.core.maps.DJIUiSettings;
import com.mapbox.mapboxsdk.maps.UiSettings;

public final class MapboxUISettings implements DJIUiSettings {
    private final UiSettings gYM;

    public MapboxUISettings(UiSettings uiSettings0) {
    }

    public final UiSettings bUT() {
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
        this.gYM.setTiltGesturesEnabled(z);
    }

    @Override  // com.dji.mapkit.core.maps.DJIUiSettings
    public void setCompassEnabled(boolean z) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIUiSettings
    public void setLogoEnable(boolean z) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIUiSettings
    public void setMyLocationButtonEnabled(boolean z) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIUiSettings
    public void setScaleControlsEnabled(boolean z) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIUiSettings
    public void setZoomControlsEnabled(boolean z) {
    }
}

