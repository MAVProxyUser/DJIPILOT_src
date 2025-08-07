package com.mapbox.turf;

import com.mapbox.geojson.Feature;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import com.mapbox.turf.models.LineIntersectsResult;
import java.util.ArrayList;
import java.util.List;

public final class TurfMisc {
    private static final String iql;

    public static Feature Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0, List list0) {
    }

    public static Feature Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0, List list0, String s) {
    }

    public static LineString Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Feature feature0, double f, double f1, String s) {
    }

    public static LineString Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineString lineString0, double f, double f1, String s) {
        List list0 = lineString0.coordinates();
        if(list0.size() >= 2) {
            if(f != f1) {
                ArrayList arrayList0 = new ArrayList(2);
                int v = 0;
                double f2;
                for(f2 = 0.0; v < list0.size() && (f < f2 || v != list0.size() - 1); f2 += TurfMeasurement.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(point0, ((Point)list0.get(v)), s)) {
                    int v1 = Double.compare(f2, f);
                    if(v1 > 0 && arrayList0.size() == 0) {
                        double f3 = f - f2;
                        if(f3 == 0.0) {
                            arrayList0.add(list0.get(v));
                            return LineString.fromLngLats(arrayList0);
                        }
                        double f4 = TurfMeasurement.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Point)list0.get(v)), ((Point)list0.get(v - 1))) - 180.0;
                        arrayList0.add(TurfMeasurement.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Point)list0.get(v)), f3, f4, s));
                    }
                    if((f2 >= f1)) {
                        double f5 = f1 - f2;
                        if(f5 == 0.0) {
                            arrayList0.add(list0.get(v));
                            return LineString.fromLngLats(arrayList0);
                        }
                        double f6 = TurfMeasurement.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Point)list0.get(v)), ((Point)list0.get(v - 1))) - 180.0;
                        arrayList0.add(TurfMeasurement.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Point)list0.get(v)), f5, f6, s));
                        return LineString.fromLngLats(arrayList0);
                    }
                    if(v1 >= 0) {
                        arrayList0.add(list0.get(v));
                    }
                    if(v == list0.size() - 1) {
                        return LineString.fromLngLats(arrayList0);
                    }
                    Point point0 = (Point)list0.get(v);
                    ++v;
                }
                if(f2 >= f) {
                    return LineString.fromLngLats(arrayList0);
                }
                throw new TurfException("Start position is beyond line");
            }
            throw new TurfException("Start and stop distance in Turf lineSliceAlong cannot equal each other.");
        }
        throw new TurfException("Turf lineSlice requires a LineString Geometry made up of at least 2 coordinates. The LineString passed in only contains " + list0.size() + ".");
    }

    public static LineString Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0, Point point1, Feature feature0) {
    }

    public static LineString Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0, Point point1, LineString lineString0) {
    }

    private static LineIntersectsResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2, double f3, double f4, double f5, double f6, double f7) {
        LineIntersectsResult lineIntersectsResult0 = LineIntersectsResult.cBD().oA(false).oB(false).cBJ();
        double f8 = f7 - f5;
        double f9 = f2 - f;
        double f10 = f6 - f4;
        double f11 = f3 - f1;
        double f12 = f8 * f9 - f10 * f11;
        if(f12 == 0.0) {
            return lineIntersectsResult0.cBE() == null || lineIntersectsResult0.cBF() == null ? null : lineIntersectsResult0;
        }
        double f13 = f1 - f5;
        double f14 = f - f4;
        double f15 = (f10 * f13 - f8 * f14) / f12;
        double f16 = (f13 * f9 - f14 * f11) / f12;
        LineIntersectsResult lineIntersectsResult1 = lineIntersectsResult0.cBI().Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Double.valueOf(f + f9 * f15)).cBJ().cBI().Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Double.valueOf(f1 + f11 * f15)).cBJ();
        if(((f15 > 0.0)) && ((f15 < 1.0))) {
            lineIntersectsResult1 = lineIntersectsResult1.cBI().oA(true).cBJ();
        }
        if(((f16 > 0.0)) && ((f16 < 1.0))) {
            lineIntersectsResult1 = lineIntersectsResult1.cBI().oB(true).cBJ();
        }
        return !lineIntersectsResult1.cBG() || !lineIntersectsResult1.cBH() ? null : lineIntersectsResult1;
    }
}

