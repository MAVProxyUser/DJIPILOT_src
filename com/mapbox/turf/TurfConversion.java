package com.mapbox.turf;

import com.google.gson.JsonObject;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.MultiLineString;
import com.mapbox.geojson.MultiPolygon;
import com.mapbox.geojson.Polygon;
import java.util.List;
import java.util.Map;

public final class TurfConversion {
    private static final Map iqk;

    static {
    }

    public static double Illlllll(double f) {
        return TurfConversion.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, "kilometers");
    }

    public static double Illllllll(double f) {
    }

    public static double Illllllllllll(double f) {
    }

    public static double Illlllllllllll(double f) {
    }

    public static FeatureCollection Wwwwwwwwwwwwwwwwwwwwwww(Feature feature0) {
    }

    public static Feature Wwwwwwwwwwwwwwwwwwwwwwww(Feature feature0) {
    }

    public static FeatureCollection Wwwwwwwwwwwwwwwwwwwwwwwww(Feature feature0) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, String s) {
        return TurfConversion.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, s, "kilometers");
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, String s) {
        return f / ((double)(((Double)TurfConversion.iqk.get(s))));
    }

    public static FeatureCollection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FeatureCollection featureCollection0) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, String s) {
        return f * ((double)(((Double)TurfConversion.iqk.get(s))));
    }

    public static Feature Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polygon polygon0) {
        return TurfConversion.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(polygon0, null);
    }

    public static FeatureCollection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FeatureCollection featureCollection0) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, String s) {
    }

    public static FeatureCollection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Feature feature0, JsonObject jsonObject0) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, String s, String s1) {
    }

    public static Feature Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Feature feature0, JsonObject jsonObject0) {
    }

    public static Feature Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polygon polygon0, JsonObject jsonObject0) {
    }

    private static Feature Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, JsonObject jsonObject0) {
        if(list0.size() > 1) {
            return Feature.fromGeometry(MultiLineString.fromLngLats(list0), jsonObject0);
        }
        return list0.size() == 1 ? Feature.fromGeometry(LineString.fromLngLats(((List)list0.get(0))), jsonObject0) : null;
    }

    public static FeatureCollection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiPolygon multiPolygon0) {
    }

    public static FeatureCollection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiPolygon multiPolygon0, JsonObject jsonObject0) {
    }
}

