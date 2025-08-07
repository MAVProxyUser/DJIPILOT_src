package com.mapbox.turf;

import com.google.gson.JsonObject;
import com.mapbox.geojson.BoundingBox;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.GeoJson;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.MultiLineString;
import com.mapbox.geojson.MultiPoint;
import com.mapbox.geojson.MultiPolygon;
import com.mapbox.geojson.Point;
import com.mapbox.geojson.Polygon;
import java.util.Iterator;
import java.util.List;

public final class TurfMeasurement {
    public static double fHO;

    static {
    }

    private TurfMeasurement() {
        throw new AssertionError("No Instances.");
    }

    private static double Illllll(double f) {
    }

    public static Feature Wwwwwwwwwwwwwwwwwwww(Feature feature0) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwww(Feature feature0) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwww(List list0, String s) {
    }

    public static double[] Wwwwwwwwwwwwwwwwwwwwww(Feature feature0) {
    }

    public static Feature Wwwwwwwwwwwwwwwwwwwwwwwwwwww(FeatureCollection featureCollection0) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FeatureCollection featureCollection0) {
        List list0 = featureCollection0.features();
        double f = 0.0;
        if(list0 != null) {
            for(Object object0: list0) {
                f += TurfMeasurement.Wwwwwwwwwwwwwwwwwwwww(((Feature)object0));
            }
        }
        return f;
    }

    private static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0) {
        if((geometry0 instanceof Polygon)) {
            return TurfMeasurement.dW(((Polygon)geometry0).coordinates());
        }
        double f = 0.0;
        if((geometry0 instanceof MultiPolygon)) {
            List list0 = ((MultiPolygon)geometry0).coordinates();
            for(int v = 0; v < list0.size(); ++v) {
                f += TurfMeasurement.dW(((List)list0.get(v)));
            }
        }
        return f;
    }

    public static Feature Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0) {
        return TurfMeasurement.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(geometry0);
    }

    public static double[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FeatureCollection featureCollection0) {
        return TurfMeasurement.dV(TurfMeta.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(featureCollection0, false));
    }

    public static double[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0) {
    }

    public static double[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0) {
    }

    public static double[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polygon polygon0) {
    }

    public static Point Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0, Point point1) {
    }

    public static Polygon Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeoJson geoJson0) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0, Point point1) {
        return TurfMeasurement.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(point0, point1, "kilometers");
    }

    public static BoundingBox Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BoundingBox boundingBox0) {
    }

    public static double[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeoJson geoJson0) {
        BoundingBox boundingBox0 = geoJson0.bbox();
        if(boundingBox0 != null) {
            return new double[]{boundingBox0.west(), boundingBox0.south(), boundingBox0.east(), boundingBox0.north()};
        }
        if((geoJson0 instanceof Geometry)) {
            return TurfMeasurement.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Geometry)geoJson0));
        }
        if((geoJson0 instanceof FeatureCollection)) {
            return TurfMeasurement.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((FeatureCollection)geoJson0));
        }
        if((geoJson0 instanceof Feature)) {
            return TurfMeasurement.Wwwwwwwwwwwwwwwwwwwwww(((Feature)geoJson0));
        }
        throw new UnsupportedOperationException("bbox type not supported for GeoJson instance");
    }

    public static double[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineString lineString0) {
        return TurfMeasurement.dV(TurfMeta.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lineString0));
    }

    public static double[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiPolygon multiPolygon0) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineString lineString0, String s) {
        return TurfMeasurement.Wwwwwwwwwwwwwwwwwwwwww(lineString0.coordinates(), s);
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiLineString multiLineString0, String s) {
        Iterator iterator0 = multiLineString0.coordinates().iterator();
        double f;
        for(f = 0.0; iterator0.hasNext(); f += TurfMeasurement.Wwwwwwwwwwwwwwwwwwwwww(((List)object0), s)) {
            Object object0 = iterator0.next();
        }
        return f;
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiPolygon multiPolygon0, String s) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0, Point point1) {
        double f = TurfConversion.Illlllllllllll(point0.longitude());
        double f1 = TurfConversion.Illlllllllllll(point1.longitude());
        double f2 = TurfConversion.Illlllllllllll(point0.latitude());
        double f3 = TurfConversion.Illlllllllllll(point1.latitude());
        double f4 = f1 - f;
        return TurfConversion.Illllllllllll(Math.atan2(Math.sin(f4) * Math.cos(f3), Math.cos(f2) * Math.sin(f3) - Math.sin(f2) * Math.cos(f3) * Math.cos(f4)));
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0, Point point1, String s) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polygon polygon0, String s) {
    }

    public static Feature Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BoundingBox boundingBox0) {
    }

    public static Feature Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BoundingBox boundingBox0, JsonObject jsonObject0, String s) {
    }

    public static Feature Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Feature feature0, JsonObject jsonObject0, String s) {
    }

    public static Feature Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FeatureCollection featureCollection0, JsonObject jsonObject0, String s) {
    }

    public static Feature Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f, JsonObject jsonObject0, String s) {
    }

    public static Point Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineString lineString0, double f, String s) {
    }

    public static Point Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0, double f, double f1, String s) {
    }

    public static Point Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, double f, String s) {
    }

    public static double[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiLineString multiLineString0) {
    }

    public static double[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiPoint multiPoint0) {
    }

    private static double[] dV(List list0) {
    }

    private static double dW(List list0) {
    }

    private static double dX(List list0) {
        int v4;
        int v3;
        int v = list0.size();
        if(v > 2) {
            double f = 0.0;
            for(int v1 = 0; v1 < v; ++v1) {
                int v2 = v - 2;
                if(v1 == v2) {
                    v3 = v - 1;
                    v4 = 0;
                }
                else {
                    v2 = v - 1;
                    if(v1 == v2) {
                        v3 = 0;
                        v4 = 1;
                    }
                    else {
                        v4 = v1 + 2;
                        v3 = v1 + 1;
                        v2 = v1;
                    }
                }
                Point point0 = (Point)list0.get(v2);
                Point point1 = (Point)list0.get(v3);
                f += (TurfMeasurement.Illllll(((Point)list0.get(v4)).longitude()) - TurfMeasurement.Illllll(point0.longitude())) * Math.sin(TurfMeasurement.Illllll(point1.latitude()));
            }
            return f * TurfMeasurement.fHO * TurfMeasurement.fHO / 2.0;
        }
        return 0.0;
    }
}

