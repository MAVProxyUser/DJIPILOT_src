package com.dji.mapkit.core;

import com.dji.mapkit.core.exceptions.MapkitInitializerException;
import java.util.HashMap;

public class Mapkit {
    public @interface MapProviderConstant {
        public static final int AMAP_PROVIDER;
        public static final int GOOGLE_MAP_PROVIDER;
        public static final int HERE_MAP_PROVIDER;
        public static final int INVALID_PROVIDER;
        public static final int MAPBOX_MAP_PROVIDER;

    }

    private static final String gTG;
    private static String gTH;
    private static String gTI;
    private static String gTJ;
    private static volatile Boolean gTK;
    private static volatile Boolean gTL;
    private static volatile Boolean gTM;
    private static int gTN;
    private static int gTO;
    private static int gTP;
    private static final HashMap gTQ;
    private static final String gTR;
    private static final String gTS;
    private static final String gTT;

    static {
    }

    public static boolean bNj() {
        if(Mapkit.gTK != null) {
            return Mapkit.gTK.booleanValue();
        }
        throw new MapkitInitializerException("You should set if Mapkit is used in mainland China, so that Mapkit can correct the coordinate offset.");
    }

    public static String bSb() {
    }

    public static String bSc() {
    }

    public static String bSd() {
        String s = Mapkit.gTJ;
        if(s != null) {
            return s;
        }
        throw new MapkitInitializerException("tian map url token is not set yet.");
    }

    public static int bSe() {
    }

    public static int bmP() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static int getMapType() {
    }

    public static boolean isInHongKong() {
        if(Mapkit.gTL != null) {
            return Mapkit.gTL.booleanValue();
        }
        throw new MapkitInitializerException("You should set if Mapkit is used in Hong Kong, so that Mapkit can correct the coordinate offset.");
    }

    public static boolean isInMacau() {
    }

    public static void lG(boolean z) {
    }

    public static void lH(boolean z) {
    }

    public static void lI(boolean z) {
    }

    public static void mO(String s) {
    }

    public static void mP(String s) {
    }

    public static void mQ(String s) {
    }

    public static void yf(int v) {
    }

    public static void yg(int v) {
    }

    public static void yh(int v) {
    }

    public static String yi(int v) {
        return (String)Mapkit.gTQ.get(Integer.valueOf(v));
    }
}

