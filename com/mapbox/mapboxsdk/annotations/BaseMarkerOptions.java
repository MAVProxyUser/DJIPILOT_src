package com.mapbox.mapboxsdk.annotations;

import android.os.Parcelable;
import com.mapbox.mapboxsdk.geometry.LatLng;

public abstract class BaseMarkerOptions implements Parcelable {
    protected Icon hYl;
    protected LatLng position;
    protected String snippet;
    protected String title;

    public BaseMarkerOptions Wwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng latLng0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(latLng0);
    }

    public BaseMarkerOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng latLng0) {
        this.position = latLng0;
        return this.cph();
    }

    public BaseMarkerOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Icon icon0) {
    }

    public BaseMarkerOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Icon icon0) {
    }

    public abstract BaseMarkerOptions cph();

    public abstract Marker cpi();

    public BaseMarkerOptions pH(String s) {
    }

    public BaseMarkerOptions pI(String s) {
    }

    public BaseMarkerOptions pJ(String s) {
    }

    public BaseMarkerOptions pK(String s) {
    }
}

