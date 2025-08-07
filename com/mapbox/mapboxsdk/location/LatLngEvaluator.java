package com.mapbox.mapboxsdk.location;

import android.animation.TypeEvaluator;
import com.mapbox.mapboxsdk.geometry.LatLng;

class LatLngEvaluator implements TypeEvaluator {
    private final LatLng ibp;

    public LatLng Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, LatLng latLng0, LatLng latLng1) {
        double f1 = latLng0.getLatitude() + (latLng1.getLatitude() - latLng0.getLatitude()) * ((double)f);
        this.ibp.setLatitude(f1);
        double f2 = latLng0.getLongitude() + (latLng1.getLongitude() - latLng0.getLongitude()) * ((double)f);
        this.ibp.setLongitude(f2);
        return this.ibp;
    }

    @Override  // android.animation.TypeEvaluator
    public Object evaluate(float f, Object object0, Object object1) {
    }
}

