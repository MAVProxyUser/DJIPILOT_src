package com.dji.mapkit.amap.annotations;

import com.amap.api.maps.model.Circle;
import com.dji.mapkit.amap.utils.AMapUtils;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.core.models.annotations.DJICircle;

public class ACircle implements DJICircle {
    Circle gRN;

    public ACircle(Circle circle0) {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJICircle
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0, Double double0) {
        this.gRN.setCenter(AMapUtils.Kkkkkkkkkk(dJILatLng0));
        this.gRN.setRadius(double0.doubleValue());
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJICircle
    public DJILatLng bRq() {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJICircle
    public float getZIndex() {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJICircle
    public boolean isVisible() {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJICircle
    public void remove() {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJICircle
    public void setFillColor(int v) {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJICircle
    public void setStrokeColor(int v) {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJICircle
    public void setVisible(boolean z) {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJICircle
    public void setZIndex(float f) {
    }
}

