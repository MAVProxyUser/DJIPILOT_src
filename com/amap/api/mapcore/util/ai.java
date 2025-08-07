package com.amap.api.mapcore.util;

import android.content.Context;
import com.amap.api.maps.model.LatLng;
import com.autonavi.amap.mapcore.DPoint;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ai {
    static double a;
    public static double b;
    public static double c;
    private static boolean d;
    private static final double[] e;
    private static final double[] f;
    private static final List g;

    static {
        ai.e = new double[]{25.575374, 120.391111};
        ai.f = new double[]{21.405235, 121.649046};
        ai.g = new ArrayList(Arrays.asList(new LatLng[]{new LatLng(23.379947, 119.757001), new LatLng(24.983296, 120.474496), new LatLng(25.518722, 121.359866), new LatLng(25.41329, 122.443582), new LatLng(24.862708, 122.288354), new LatLng(24.461292, 122.188319), new LatLng(21.584761, 120.968923), new LatLng(21.830837, 120.654445)}));
        ai.b = 6378245.0;
        ai.c = 0.006693;
    }

    private static double a(double f) {
    }

    public static double a(double f, double f1) {
    }

    private static double a(double f, int v) {
    }

    public static LatLng a(Context context0, LatLng latLng0) {
        if(context0 == null) {
            return null;
        }
        if(!ej.a(latLng0.latitude, latLng0.longitude)) {
            return latLng0;
        }
        DPoint dPoint0 = ai.a(DPoint.obtain(latLng0.longitude, latLng0.latitude), ai.d);
        LatLng latLng1 = new LatLng(dPoint0.y, dPoint0.x, false);
        dPoint0.recycle();
        return latLng1;
    }

    public static LatLng a(LatLng latLng0) {
    }

    private static DPoint a(double f, double f1, double f2, double f3) {
    }

    private static DPoint a(double f, double f1, int v) {
    }

    private static DPoint a(DPoint dPoint0, boolean z) {
    }

    private static double b(double f) {
    }

    public static double b(double f, double f1) {
        return Math.sin(f1 / 100000.0) * (f / 18000.0) + Math.cos(f / 100000.0) * (f1 / 9000.0);
    }

    public static LatLng b(Context context0, LatLng latLng0) {
    }

    public static boolean c(double f, double f1) {
    }

    public static double d(double f, double f1) {
    }

    public static double e(double f, double f1) {
        double f2 = f * 0.1;
        return f + 300.0 + f1 * 2.0 + f2 * f + f2 * f1 + Math.sqrt(Math.abs(f)) * 0.1 + (Math.sin(6.0 * f * ai.a) * 20.0 + Math.sin(f * 2.0 * ai.a) * 20.0) * 2.0 / 3.0 + (Math.sin(ai.a * f) * 20.0 + Math.sin(f / 3.0 * ai.a) * 40.0) * 2.0 / 3.0 + (Math.sin(f / 12.0 * ai.a) * 150.0 + Math.sin(f / 30.0 * ai.a) * 300.0) * 2.0 / 3.0;
    }

    private static DPoint f(double f, double f1) {
    }

    private static DPoint g(double f, double f1) {
        DPoint dPoint0 = DPoint.obtain();
        double f2 = f * f + f1 * f1;
        double f3 = Math.sin(ai.b(f) + Math.atan2(f1, f)) * (ai.a(f1) + Math.sqrt(f2)) + 0.006;
        dPoint0.x = ai.a(Math.cos(ai.b(f) + Math.atan2(f1, f)) * (ai.a(f1) + Math.sqrt(f2)) + 0.0065, 8);
        dPoint0.y = ai.a(f3, 8);
        return dPoint0;
    }

    private static LatLng h(double f, double f1) {
    }

    private static LatLng i(double f, double f1) {
    }
}

