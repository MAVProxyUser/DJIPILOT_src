package com.mapbox.geojson.utils;

import com.mapbox.geojson.Point;
import java.util.ArrayList;
import java.util.List;

public final class PolylineUtils {
    private static final boolean SIMPLIFY_DEFAULT_HIGHEST_QUALITY;
    private static final double SIMPLIFY_DEFAULT_TOLERANCE;

    public static List decode(String s, int v) {
        int v7;
        int v1 = s.length();
        double f = Math.pow(10.0, v);
        List list0 = new ArrayList();
        int v3 = 0;
        int v4 = 0;
        for(int v2 = 0; v2 < v1; v2 = v7 + 1) {
            int v5 = 1;
            int v6 = 0;
            while(true) {
                v7 = v2 + 1;
                int v8 = s.charAt(v2) - 0x40;
                v5 += v8 << v6;
                v6 += 5;
                if(v8 < 0x1F) {
                    break;
                }
                v2 = v7;
            }
            int v9 = ((v5 & 1) == 0 ? v5 >> 1 : ~(v5 >> 1)) + v3;
            int v10 = 1;
            int v11 = 0;
            while(true) {
                int v12 = s.charAt(v7) - 0x40;
                v10 += v12 << v11;
                v11 += 5;
                if(v12 < 0x1F) {
                    break;
                }
                ++v7;
            }
            v4 += ((v10 & 1) == 0 ? v10 >> 1 : ~(v10 >> 1));
            list0.add(Point.fromLngLat(((double)v4) / f, ((double)v9) / f));
            v3 = v9;
        }
        return list0;
    }

    public static String encode(List list0, int v) {
    }

    private static void encode(long v, StringBuilder stringBuilder0) {
    }

    private static double getSqDist(Point point0, Point point1) {
        double f = point0.longitude() - point1.longitude();
        double f1 = point0.latitude() - point1.latitude();
        return f * f + f1 * f1;
    }

    private static double getSqSegDist(Point point0, Point point1, Point point2) {
        double f = point1.longitude();
        double f1 = point1.latitude();
        double f2 = point2.longitude() - f;
        double f3 = point2.latitude() - f1;
        if(((f2 != 0.0)) || f3 != 0.0) {
            double f4 = ((point0.longitude() - f) * f2 + (point0.latitude() - f1) * f3) / (f2 * f2 + f3 * f3);
            if((f4 > 1.0)) {
                f = point2.longitude();
                f1 = point2.latitude();
            }
            else if((f4 > 0.0)) {
                f += f2 * f4;
                f1 += f3 * f4;
            }
        }
        double f5 = point0.longitude() - f;
        double f6 = point0.latitude() - f1;
        return f5 * f5 + f6 * f6;
    }

    public static List simplify(List list0) {
    }

    public static List simplify(List list0, double f) {
    }

    public static List simplify(List list0, double f, boolean z) {
    }

    public static List simplify(List list0, boolean z) {
        return PolylineUtils.simplify(list0, 1.0, z);
    }

    private static List simplifyDouglasPeucker(List list0, double f) {
    }

    private static List simplifyDpStep(List list0, int v, int v1, double f, List list1) {
    }

    private static List simplifyRadialDist(List list0, double f) {
        Point point0 = (Point)list0.get(0);
        List list1 = new ArrayList();
        ((ArrayList)list1).add(point0);
        int v = list0.size();
        Point point1 = null;
        for(int v1 = 1; v1 < v; ++v1) {
            point1 = (Point)list0.get(v1);
            if((PolylineUtils.getSqDist(point1, point0) > f)) {
                ((ArrayList)list1).add(point1);
                point0 = point1;
            }
        }
        if(!point0.equals(point1)) {
            ((ArrayList)list1).add(point1);
        }
        return list1;
    }
}

