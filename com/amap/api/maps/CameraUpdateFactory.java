package com.amap.api.maps;

import android.graphics.Point;
import android.util.Log;
import com.amap.api.mapcore.util.ah;
import com.amap.api.maps.model.CameraPosition;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.LatLngBounds;
import com.autonavi.amap.mapcore.IPoint;

public final class CameraUpdateFactory {
    public static CameraUpdate changeBearing(float f) {
    }

    public static CameraUpdate changeBearingGeoCenter(float f, IPoint iPoint0) {
        if(iPoint0 == null) {
            Log.w("CameraUpdateFactory", "geoPoint is null");
            return new CameraUpdate(ah.c());
        }
        return new CameraUpdate(ah.b(f % 360.0f, new Point(iPoint0.x, iPoint0.y)));
    }

    public static CameraUpdate changeLatLng(LatLng latLng0) {
    }

    public static CameraUpdate changeTilt(float f) {
    }

    public static CameraUpdate newCameraPosition(CameraPosition cameraPosition0) {
    }

    public static CameraUpdate newLatLng(LatLng latLng0) {
    }

    public static CameraUpdate newLatLngBounds(LatLngBounds latLngBounds0, int v) {
    }

    public static CameraUpdate newLatLngBounds(LatLngBounds latLngBounds0, int v, int v1, int v2) {
        if(latLngBounds0 == null) {
            Log.w("CameraUpdateFactory", "bounds is null");
            return new CameraUpdate(ah.c());
        }
        return new CameraUpdate(ah.a(latLngBounds0, v, v1, v2));
    }

    public static CameraUpdate newLatLngBoundsRect(LatLngBounds latLngBounds0, int v, int v1, int v2, int v3) {
    }

    public static CameraUpdate newLatLngZoom(LatLng latLng0, float f) {
    }

    public static CameraUpdate scrollBy(float f, float f1) {
    }

    public static CameraUpdate zoomBy(float f) {
    }

    public static CameraUpdate zoomBy(float f, Point point0) {
    }

    public static CameraUpdate zoomIn() {
    }

    public static CameraUpdate zoomOut() {
        return new CameraUpdate(ah.b());
    }

    public static CameraUpdate zoomTo(float f) {
    }
}

