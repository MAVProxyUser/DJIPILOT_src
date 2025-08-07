package com.mapbox.turf;

import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.MultiPolygon;
import com.mapbox.geojson.Point;
import com.mapbox.geojson.Polygon;
import java.util.ArrayList;
import java.util.List;

public final class TurfJoins {
    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0, List list0) {
        int v = list0.size() - 1;
        int v2 = 0;
        for(int v1 = 0; v1 < list0.size(); ++v1) {
            double f = ((Point)list0.get(v1)).longitude();
            double f1 = ((Point)list0.get(v1)).latitude();
            double f2 = ((Point)list0.get(v)).longitude();
            double f3 = ((Point)list0.get(v)).latitude();
            if((f1 > point0.latitude() ? 1 : 0) != (f3 > point0.latitude() ? 1 : 0) && ((point0.longitude() < (f2 - f) * (point0.latitude() - f1) / (f3 - f1) + f))) {
                v2 ^= 1;
            }
            v = v1;
        }
        return v2 != 0;
    }

    public static FeatureCollection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FeatureCollection featureCollection0, FeatureCollection featureCollection1) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0, MultiPolygon multiPolygon0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0, Polygon polygon0) {
        List list0 = polygon0.coordinates();
        ArrayList arrayList0 = new ArrayList();
        arrayList0.add(list0);
        return TurfJoins.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(point0, MultiPolygon.fromLngLats(arrayList0));
    }
}

