package com.amap.api.maps.model;

import com.autonavi.amap.mapcore.DPoint;

public class WeightedLatLng {
    public static final double DEFAULT_INTENSITY;
    public final double intensity;
    public final LatLng latLng;
    private DPoint mPoint;

    public WeightedLatLng(LatLng latLng0) {
    }

    public WeightedLatLng(LatLng latLng0, double f) {
    }

    protected DPoint getPoint() {
    }
}

