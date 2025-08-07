package com.mapbox.geojson.utils;

public class GeoJsonUtils {
    private static long MAX_DOUBLE_TO_ROUND;
    private static double ROUND_PRECISION;

    static {
        GeoJsonUtils.MAX_DOUBLE_TO_ROUND = (long)(9223372036854776000.0 / GeoJsonUtils.ROUND_PRECISION);
    }

    public static double trim(double f) {
    }
}

