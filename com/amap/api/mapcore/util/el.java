package com.amap.api.mapcore.util;

import com.amap.api.maps.model.LatLng;

public class el {
    private static double a(LatLng latLng0, LatLng latLng1) {
    }

    private static double a(LatLng latLng0, LatLng latLng1, LatLng latLng2) {
    }

    public static boolean a(LatLng latLng0, LatLng latLng1, LatLng latLng2, LatLng latLng3) {
    }

    private static LatLng b(LatLng latLng0, LatLng latLng1) {
    }

    private static boolean b(LatLng latLng0, LatLng latLng1, LatLng latLng2) {
        return (((latLng0.longitude - latLng1.longitude < 0.0 ? latLng0.longitude : latLng1.longitude) <= latLng2.longitude)) && ((latLng2.longitude <= (latLng0.longitude - latLng1.longitude > 0.0 ? latLng0.longitude : latLng1.longitude))) && (((latLng0.latitude - latLng1.latitude < 0.0 ? latLng0.latitude : latLng1.latitude) <= latLng2.latitude)) && ((latLng2.latitude <= (latLng0.latitude - latLng1.latitude > 0.0 ? latLng0.latitude : latLng1.latitude)));
    }
}

