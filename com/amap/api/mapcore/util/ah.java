package com.amap.api.mapcore.util;

import android.graphics.Point;
import com.amap.api.maps.model.CameraPosition;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.LatLngBounds;
import com.autonavi.amap.mapcore.AbstractCameraUpdateMessage.Type;
import com.autonavi.amap.mapcore.AbstractCameraUpdateMessage;

public class ah {
    public static AbstractCameraUpdateMessage a() {
    }

    public static AbstractCameraUpdateMessage a(float f) {
        AbstractCameraUpdateMessage abstractCameraUpdateMessage0 = new ae();
        abstractCameraUpdateMessage0.nowType = Type.newCameraPosition;
        abstractCameraUpdateMessage0.zoom = f;
        return abstractCameraUpdateMessage0;
    }

    public static AbstractCameraUpdateMessage a(float f, float f1) {
    }

    public static AbstractCameraUpdateMessage a(float f, Point point0) {
        AbstractCameraUpdateMessage abstractCameraUpdateMessage0 = new ag();
        abstractCameraUpdateMessage0.nowType = Type.zoomBy;
        abstractCameraUpdateMessage0.amount = f;
        abstractCameraUpdateMessage0.focus = point0;
        return abstractCameraUpdateMessage0;
    }

    public static AbstractCameraUpdateMessage a(Point point0) {
    }

    public static AbstractCameraUpdateMessage a(CameraPosition cameraPosition0) {
    }

    public static AbstractCameraUpdateMessage a(LatLng latLng0) {
    }

    public static AbstractCameraUpdateMessage a(LatLng latLng0, float f) {
    }

    public static AbstractCameraUpdateMessage a(LatLngBounds latLngBounds0, int v) {
    }

    public static AbstractCameraUpdateMessage a(LatLngBounds latLngBounds0, int v, int v1, int v2) {
        AbstractCameraUpdateMessage abstractCameraUpdateMessage0 = new ad();
        abstractCameraUpdateMessage0.nowType = Type.newLatLngBoundsWithSize;
        abstractCameraUpdateMessage0.bounds = latLngBounds0;
        abstractCameraUpdateMessage0.paddingLeft = v2;
        abstractCameraUpdateMessage0.paddingRight = v2;
        abstractCameraUpdateMessage0.paddingTop = v2;
        abstractCameraUpdateMessage0.paddingBottom = v2;
        abstractCameraUpdateMessage0.width = v;
        abstractCameraUpdateMessage0.height = v1;
        return abstractCameraUpdateMessage0;
    }

    public static AbstractCameraUpdateMessage a(LatLngBounds latLngBounds0, int v, int v1, int v2, int v3) {
    }

    public static AbstractCameraUpdateMessage b() {
    }

    public static AbstractCameraUpdateMessage b(float f) {
    }

    public static AbstractCameraUpdateMessage b(float f, Point point0) {
    }

    public static AbstractCameraUpdateMessage c() {
    }

    public static AbstractCameraUpdateMessage c(float f) {
    }

    public static AbstractCameraUpdateMessage d(float f) {
    }
}

