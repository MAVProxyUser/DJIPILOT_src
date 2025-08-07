package com.dji.mapkit.amap.annotations;

import com.amap.api.maps.model.Marker;
import com.dji.mapkit.amap.map.AMapDelegate;
import com.dji.mapkit.amap.utils.AMapUtils;
import com.dji.mapkit.core.models.DJIBitmapDescriptor;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.core.models.annotations.DJIMarker;

public class AMarker extends DJIMarker {
    Marker gRP;
    private AMapDelegate gRQ;

    public AMarker(Marker marker0, AMapDelegate aMapDelegate0) {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIMarker
    public void Kkkkkkkkkkkkkk(DJILatLng dJILatLng0) {
        this.Kkkkk(dJILatLng0);
        this.gRP.setPosition(AMapUtils.Kkkkkkkkkk(dJILatLng0));
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIMarker
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIBitmapDescriptor dJIBitmapDescriptor0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIMarker
    public String getTitle() {
    }

    @Override
    public int hashCode() {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIMarker
    public void hideInfoWindow() {
        this.gRP.hideInfoWindow();
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIMarker
    public boolean isDraggable() {
        return false;
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIMarker
    public boolean isInfoWindowShown() {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIMarker
    public boolean isVisible() {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIMarker
    public void remove() {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIMarker
    public void setAnchor(float f, float f1) {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIMarker
    public void setDraggable(boolean z) {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIMarker
    public void setRotation(float f) {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIMarker
    public void setTitle(String s) {
        this.gRP.setTitle(s);
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIMarker
    public void setVisible(boolean z) {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIMarker
    public void showInfoWindow() {
    }
}

