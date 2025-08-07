package com.dji.mapkit.map.mapbox.utils;

public class SourceIdUtils {
    public static final String hdA;
    public static final String hdB;
    public static final String hdC;
    public static final String hdD;
    public static final String hdE;
    public static final String hdF;
    public static final String hdG;
    public static final String hdH;
    public static final String hdI;
    public static final String hdJ;
    public static final String hdK;
    public static final String hdL;
    public static final String hdM;
    public static final String hdN;
    public static final int hdO;
    public static final int hdP;
    public static final int hdQ;
    private static int hdR;
    private static int hdS;
    private static final String hdT;
    private static final String hdU;
    private static int hdV;
    private static int hdW;
    private static final String hdX;
    private static final String hdY;

    static {
    }

    public static String bXZ() {
    }

    public static String bYa() {
    }

    public static String bYb() {
        if(SourceIdUtils.hdV == 0x7FFFFFFF) {
            SourceIdUtils.hdV = 0x80000000;
        }
        ++SourceIdUtils.hdV;
        return "file_tile_source_" + SourceIdUtils.hdV;
    }

    public static String bYc() {
        if(SourceIdUtils.hdW == 0x7FFFFFFF) {
            SourceIdUtils.hdW = 0x80000000;
        }
        ++SourceIdUtils.hdW;
        return "file_tile_layer_" + SourceIdUtils.hdW;
    }
}

