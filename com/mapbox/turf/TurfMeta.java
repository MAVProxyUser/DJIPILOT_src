package com.mapbox.turf;

import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.MultiLineString;
import com.mapbox.geojson.MultiPoint;
import com.mapbox.geojson.MultiPolygon;
import com.mapbox.geojson.Point;
import com.mapbox.geojson.Polygon;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public final class TurfMeta {
    public static Point Wwwwwwwwwwwwwwwwwwwwwwwwww(Feature feature0) {
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0) {
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineString lineString0) {
        return TurfMeta.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ArrayList(), lineString0);
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Feature feature0, boolean z) {
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiLineString multiLineString0) {
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiPoint multiPoint0) {
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FeatureCollection featureCollection0, boolean z) {
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiPolygon multiPolygon0, boolean z) {
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polygon polygon0, boolean z) {
    }

    private static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Feature feature0, boolean z) {
    }

    private static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Geometry geometry0, boolean z) {
    }

    private static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, LineString lineString0) {
    }

    private static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, MultiLineString multiLineString0) {
        for(int v = 0; v < multiLineString0.coordinates().size(); ++v) {
            list0.addAll(((Collection)multiLineString0.coordinates().get(v)));
        }
        return list0;
    }

    private static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, MultiPoint multiPoint0) {
        list0.addAll(multiPoint0.coordinates());
        return list0;
    }

    private static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, MultiPolygon multiPolygon0, boolean z) {
    }

    private static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Point point0) {
    }

    private static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Polygon polygon0, boolean z) {
    }
}

