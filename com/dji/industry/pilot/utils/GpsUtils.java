package com.dji.industry.pilot.utils;

import android.graphics.Path;
import android.graphics.Region;
import android.location.Location;
import com.dji.industry.pilot.domain.model.Location2D;
import com.dji.industry.pilot.domain.model.Location3D;
import com.dji.mapkit.core.models.DJILatLng;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.common.flightcontroller.adsb.AirSenseDirection;
import dji.common.model.LocationCoordinate2D;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GpsUtils {
    static class Rectangle {
        public double gEw;
        public double gEx;
        public double gEy;
        public double gEz;

        public Rectangle(double f, double f1, double f2, double f3) {
            this.gEw = Math.min(f1, f3);
            this.gEx = Math.max(f, f2);
            this.gEy = Math.max(f1, f3);
            this.gEz = Math.min(f, f2);
        }
    }

    public static boolean OPEN;
    private static final float[] cUq;
    private static final double gEo;
    public static final double gEp;
    private static final float gEq;
    private static Rectangle[] gEr;
    private static Rectangle[] gEs;
    private static List gEt;
    private static int gEu;

    static {
    }

    public static boolean Kkkkkkkkkkkkkk(int v, int v1, int v2) {
    }

    public static Location Kkkkkkkkkkkkkkk(DJILatLng dJILatLng0) {
    }

    public static boolean Kkkkkkkkkkkkkkkk(DJILatLng dJILatLng0) {
    }

    public static DJILatLng Kkkkkkkkkkkkkkkkk(DJILatLng dJILatLng0) {
        double f = dJILatLng0.longitude - 0.01;
        double f1 = dJILatLng0.longitude + 0.01;
        double f2 = 0.0;
        double f3 = dJILatLng0.latitude + 0.01;
        double f4 = dJILatLng0.latitude - 0.01;
        double f5 = 0.0;
        int v = 0;
        while(v < 30) {
            double f6 = (f4 + f3) / 2.0;
            double f7 = (f + f1) / 2.0;
            DJILatLng dJILatLng1 = new DJILatLng(f6, f7);
            DJILatLng dJILatLng2 = GpsUtils.Kkkkkkkkkkkkkkkkkkkkk(new DJILatLng(f6, f7));
            double f8 = f6;
            double f9 = f7;
            double f10 = dJILatLng2.latitude - dJILatLng0.latitude;
            double f11 = f4;
            double f12 = dJILatLng2.longitude - dJILatLng0.longitude;
            if(((Math.abs(f10) < 0.000001)) && ((Math.abs(f12) < 0.000001))) {
                return dJILatLng1;
            }
            if((f10 > 0.0)) {
                f3 = f8;
            }
            else {
                f11 = f8;
            }
            if((f12 > 0.0)) {
                f1 = f9;
            }
            else {
                f = f9;
            }
            ++v;
            f5 = f8;
            f2 = f9;
            f4 = f11;
        }
        return new DJILatLng(f5, f2);
    }

    public static boolean Kkkkkkkkkkkkkkkkk(double f, double f1) {
    }

    public static DJILatLng Kkkkkkkkkkkkkkkkkk(DJILatLng dJILatLng0) {
    }

    public static boolean Kkkkkkkkkkkkkkkkkk(double f, double f1) {
    }

    public static DJILatLng Kkkkkkkkkkkkkkkkkkk(DJILatLng dJILatLng0) {
    }

    public static boolean Kkkkkkkkkkkkkkkkkkk(double f, double f1) {
    }

    public static DJILatLng Kkkkkkkkkkkkkkkkkkkk(DJILatLng dJILatLng0) {
    }

    public static boolean Kkkkkkkkkkkkkkkkkkkk(double f, double f1) {
    }

    public static DJILatLng Kkkkkkkkkkkkkkkkkkkkk(DJILatLng dJILatLng0) {
    }

    public static boolean Kkkkkkkkkkkkkkkkkkkkk(double f, double f1) {
    }

    private static double Kkkkkkkkkkkkkkkkkkkkkk(double f, double f1) {
    }

    private static DJILatLng Kkkkkkkkkkkkkkkkkkkkkk(DJILatLng dJILatLng0) {
    }

    private static double Kkkkkkkkkkkkkkkkkkkkkkk(double f, double f1) {
    }

    public static double[] Wwwwwww(double f) {
    }

    public static boolean Wwwwwwwwwwww(Location2D location2D0) {
    }

    public static Location2D Wwwwwwwwwwwww(Location2D location2D0) {
    }

    public static Location2D Wwwwwwwwwwwwww(Location2D location2D0) {
    }

    public static Location2D Wwwwwwwwwwwwwww(Location2D location2D0) {
    }

    public static Location2D Wwwwwwwwwwwwwwww(Location2D location2D0) {
    }

    private static Location2D Wwwwwwwwwwwwwwwww(Location2D location2D0) {
    }

    private static float Wwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2) {
    }

    public static Location3D Wwwwwwwwwwwwwwwwwwwwwwww(Location3D location3D0) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2) {
    }

    public static Location3D Wwwwwwwwwwwwwwwwwwwwwwwww(Location3D location3D0) {
    }

    public static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0, DJILatLng dJILatLng1) {
    }

    public static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2, double f3) {
        Arrays.fill(GpsUtils.cUq, 0.0f);
        Location.distanceBetween(f, f1, f2, f3, GpsUtils.cUq);
        float[] arr_f = GpsUtils.cUq;
        if((arr_f[0] <= 0.0f)) {
            arr_f[0] = 0.0f;
        }
        return GpsUtils.cUq[0];
    }

    public static double[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, int v) {
        double[] arr_f = new double[2];
        arr_f[0] = (double)(((int)f));
        arr_f[1] = new BigDecimal(Math.abs(f - arr_f[0]) * 60.0).setScale(v, RoundingMode.HALF_UP).doubleValue();
        if(arr_f[1] == 60.0) {
            arr_f[0] += (arr_f[0] >= 0.0 ? 1.0 : -1.0);
            arr_f[1] = 0.0;
        }
        return arr_f;
    }

    public static float[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location2D location2D0, Location2D location2D1) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2, double f3) {
    }

    public static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location2D location2D0, Location2D location2D1) {
    }

    public static double[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, int v) {
        double[] arr_f = new double[3];
        arr_f[0] = (double)(((int)f));
        double f1 = Math.abs(f - arr_f[0]) * 60.0;
        arr_f[1] = (double)(((int)f1));
        arr_f[2] = (double)(((float)((f1 - ((double)(((int)arr_f[1])))) * 60.0)));
        arr_f[2] = new BigDecimal(arr_f[2]).setScale(v, RoundingMode.HALF_UP).doubleValue();
        double f2 = 1.0;
        if(arr_f[2] == 60.0) {
            ++arr_f[1];
            arr_f[2] = 0.0;
        }
        if(arr_f[1] == 60.0) {
            double f3 = arr_f[0];
            if(arr_f[0] < 0.0) {
                f2 = -1.0;
            }
            arr_f[0] = f3 + f2;
            arr_f[1] = 0.0;
        }
        return arr_f;
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationCoordinate3D locationCoordinate3D0, LocationCoordinate3D locationCoordinate3D1) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2, int v) {
    }

    public static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2, double f3) {
    }

    public static Location2D Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location2D location2D0, float f, AirSenseDirection airSenseDirection0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, ArrayList arrayList0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rectangle gpsUtils$Rectangle0, Location2D location2D0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rectangle gpsUtils$Rectangle0, DJILatLng dJILatLng0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, double f, double f1) {
    }

    private static boolean au(int v, int v1) {
        Path path0 = new Path();
        path0.moveTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(48.0, 58.0, 42.64), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(87.0, 5.0, 59.19));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(46.0, 43.0, 33.27), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(85.0, 25.0, 26.56));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(47.0, 0.0, 18.85), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(83.0, 13.0, 32.25));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(44.0, 51.0, 45.02), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(79.0, 52.0, 21.83));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(42.0, 6.0, 38.75), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(80.0, 16.0, 38.32));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(40.0, 26.0, 33.02), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(74.0, 52.0, 43.66));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(38.0, 46.0, 42.06), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(73.0, 45.0, 47.54));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(35.0, 40.0, 53.53), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(77.0, 17.0, 50.18));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(35.0, 18.0, 19.61), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(80.0, 25.0, 3.57));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(33.0, 47.0, 49.88), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(79.0, 4.0, 29.33));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(31.0, 30.0, 12.49), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(78.0, 27.0, 15.1));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(29.0, 56.0, 32.62), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(81.0, 15.0, 44.46));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(27.0, 11.0, 56.65), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(89.0, 1.0, 43.6));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(28.0, 12.0, 41.71), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(97.0, 27.0, 43.41));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(25.0, 53.0, 39.08), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(98.0, 48.0, 8.7));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(24.0, 39.0, 34.05), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(97.0, 28.0, 21.2));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(23.0, 45.0, 59.97), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(97.0, 39.0, 54.56));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(21.0, 6.0, 32.01), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(101.0, 21.0, 31.23));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(22.0, 39.0, 1.59), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(103.0, 26.0, 4.0));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(20.0, 16.0, 53.73), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(107.0, 49.0, 47.06));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(15.0, 47.0, 6.87), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(108.0, 54.0, 19.46));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(14.0, 53.0, 53.7), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(114.0, 38.0, 35.08));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(21.0, 4.0, 46.9), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(121.0, 47.0, 25.12));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(30.0, 4.0, 39.55), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(125.0, 46.0, 41.78));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(39.0, 29.0, 30.38), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(123.0, 11.0, 52.45));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(42.0, 46.0, 30.75), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(131.0, 10.0, 38.6));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(48.0, 15.0, 27.43), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(134.0, 46.0, 49.54));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(49.0, 29.0, 41.88), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(127.0, 50.0, 21.5));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(53.0, 6.0, 13.32), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(125.0, 9.0, 54.19));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(52.0, 52.0, 56.58), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(119.0, 52.0, 42.41));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(48.0, 5.0, 29.2), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(115.0, 17.0, 35.36));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(46.0, 32.0, 0.41), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(119.0, 44.0, 29.7));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(44.0, 36.0, 38.94), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(111.0, 41.0, 41.13));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(42.0, 13.0, 8.78), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(107.0, 12.0, 24.35));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(42.0, 43.0, 53.7), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(96.0, 26.0, 11.34));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(44.0, 44.0, 42.52), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(93.0, 47.0, 30.02));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(45.0, 18.0, 42.86), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(90.0, 47.0, 27.32));
        path0.lineTo(GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(47.0, 45.0, 6.43), GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwww(90.0, 10.0, 4.97));
        path0.close();
        Region region0 = new Region();
        Region region1 = new Region();
        region1.set(GpsUtils.gEu, GpsUtils.gEu * 73, GpsUtils.gEu * 55, GpsUtils.gEu * 0x8A);
        region0.setPath(path0, region1);
        return !region0.contains(v, v1);
    }

    public static boolean checkGpsNumValid(int v) {
    }

    public static boolean checkLatitude(double f) {
    }

    public static boolean checkLongitude(double f) {
    }

    public static LocationCoordinate2D dh(List list0) {
    }

    public static int xn(int v) {
        if(v != 0 && v < 50) {
            if(v <= 7) {
                return 1;
            }
            return v <= 10 ? v - 6 : 5;
        }
        return 0;
    }

    class com.dji.industry.pilot.utils.GpsUtils.1 {
        static final int[] gEv;

        static {
        }
    }

}

