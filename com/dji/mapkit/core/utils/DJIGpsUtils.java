package com.dji.mapkit.core.utils;

import com.dji.mapkit.core.Mapkit;
import com.dji.mapkit.core.models.DJILatLng;

public class DJIGpsUtils {
    static class DeltaLatLngCache {
        private double latitude;
        private double longitude;

        private DeltaLatLngCache() {
        }

        DeltaLatLngCache(com.dji.mapkit.core.utils.DJIGpsUtils.1 dJIGpsUtils$10) {
        }

        static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeltaLatLngCache dJIGpsUtils$DeltaLatLngCache0) {
        }

        static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeltaLatLngCache dJIGpsUtils$DeltaLatLngCache0, double f) {
        }

        static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeltaLatLngCache dJIGpsUtils$DeltaLatLngCache0) {
            return dJIGpsUtils$DeltaLatLngCache0.latitude;
        }

        static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeltaLatLngCache dJIGpsUtils$DeltaLatLngCache0, double f) {
        }
    }

    static class Rectangle {
        public double gEw;
        public double gEx;
        public double gEy;
        public double gEz;

        public Rectangle(double f, double f1, double f2, double f3) {
        }
    }

    public static boolean OPEN;
    private static final double gEo;
    private static final double gUA;
    private static Rectangle[] gWA;
    private static final DeltaLatLngCache gWy;
    private static Rectangle[] gWz;

    static {
    }

    public static boolean Illlllllllllllllllllllll(DJILatLng dJILatLng0) {
    }

    public static DJILatLng Illllllllllllllllllllllll(DJILatLng dJILatLng0) {
    }

    public static DJILatLng Illlllllllllllllllllllllll(DJILatLng dJILatLng0) {
        if(!Mapkit.bNj() && !Mapkit.isInHongKong() && !Mapkit.isInMacau()) {
            return dJILatLng0;
        }
        DJILatLng dJILatLng1 = DJIGpsUtils.Kkkkkkkkkkkkkkkkkkkkkk(dJILatLng0);
        return new DJILatLng(dJILatLng0.latitude - dJILatLng1.latitude, dJILatLng0.longitude - dJILatLng1.longitude, dJILatLng0.getAltitude(), dJILatLng0.getAccuracy(), dJILatLng0.getTime());
    }

    public static DJILatLng Illllllllllllllllllllllllll(DJILatLng dJILatLng0) {
    }

    public static DJILatLng Illlllllllllllllllllllllllll(DJILatLng dJILatLng0) {
    }

    private static DeltaLatLngCache Kkkkkkkkkkkkkkkk(double f, double f1) {
    }

    public static boolean Kkkkkkkkkkkkkkkk(DJILatLng dJILatLng0) {
    }

    public static DJILatLng Kkkkkkkkkkkkkkkkk(DJILatLng dJILatLng0) {
    }

    public static DJILatLng Kkkkkkkkkkkkkkkkkk(DJILatLng dJILatLng0) {
    }

    public static DJILatLng Kkkkkkkkkkkkkkkkkkk(DJILatLng dJILatLng0) {
    }

    private static double Kkkkkkkkkkkkkkkkkkkkkk(double f, double f1) {
        double f2 = f * 0.1;
        return f + 300.0 + f1 * 2.0 + f2 * f + f2 * f1 + Math.sqrt(Math.abs(f)) * 0.1 + (Math.sin(6.0 * f * 3.141593) * 20.0 + Math.sin(f * 2.0 * 3.141593) * 20.0) * 2.0 / 3.0 + (Math.sin(f * 3.141593) * 20.0 + Math.sin(f / 3.0 * 3.141593) * 40.0) * 2.0 / 3.0 + (Math.sin(f / 12.0 * 3.141593) * 150.0 + Math.sin(f / 30.0 * 3.141593) * 300.0) * 2.0 / 3.0;
    }

    private static DJILatLng Kkkkkkkkkkkkkkkkkkkkkk(DJILatLng dJILatLng0) {
    }

    private static double Kkkkkkkkkkkkkkkkkkkkkkk(double f, double f1) {
    }

    private static boolean Wwwww(double f) {
    }

    public static boolean Wwwwwwwwwwwwwwwwww(double f, double f1) {
    }

    private static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2, double f3) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0, DJILatLng dJILatLng1) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2, double f3) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2, double f3) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rectangle dJIGpsUtils$Rectangle0, DJILatLng dJILatLng0) {
        return ((dJIGpsUtils$Rectangle0.gEw <= dJILatLng0.longitude)) && ((dJIGpsUtils$Rectangle0.gEy >= dJILatLng0.longitude)) && ((dJIGpsUtils$Rectangle0.gEx >= dJILatLng0.latitude)) && ((dJIGpsUtils$Rectangle0.gEz <= dJILatLng0.latitude));
    }

    class com.dji.mapkit.core.utils.DJIGpsUtils.1 {
    }

}

