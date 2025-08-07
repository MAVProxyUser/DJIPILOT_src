package com.drew.metadata.exif;

import com.drew.lang.GeoLocation;
import java.util.Date;
import java.util.HashMap;

public class GpsDirectory extends ExifDirectoryBase {
    protected static final HashMap hrp;
    public static final int huI;
    public static final int huJ;
    public static final int huK;
    public static final int huL;
    public static final int huM;
    public static final int huN;
    public static final int huO;
    public static final int huP;
    public static final int huQ;
    public static final int huR;
    public static final int huS;
    public static final int huT;
    public static final int huU;
    public static final int huV;
    public static final int huW;
    public static final int huX;
    public static final int huY;
    public static final int huZ;
    public static final int hva;
    public static final int hvb;
    public static final int hvc;
    public static final int hvd;
    public static final int hve;
    public static final int hvf;
    public static final int hvg;
    public static final int hvh;
    public static final int hvi;
    public static final int hvj;
    public static final int hvk;
    public static final int hvl;
    public static final int hvm;

    static {
        GpsDirectory.hrp = new HashMap();
        GpsDirectory.Wwwwwwwwwwwwwwwww(GpsDirectory.hrp);
        GpsDirectory.hrp.put(Integer.valueOf(0), "GPS Version ID");
        GpsDirectory.hrp.put(Integer.valueOf(1), "GPS Latitude Ref");
        GpsDirectory.hrp.put(Integer.valueOf(2), "GPS Latitude");
        GpsDirectory.hrp.put(Integer.valueOf(3), "GPS Longitude Ref");
        GpsDirectory.hrp.put(Integer.valueOf(4), "GPS Longitude");
        GpsDirectory.hrp.put(Integer.valueOf(5), "GPS Altitude Ref");
        GpsDirectory.hrp.put(Integer.valueOf(6), "GPS Altitude");
        GpsDirectory.hrp.put(Integer.valueOf(7), "GPS Time-Stamp");
        GpsDirectory.hrp.put(Integer.valueOf(8), "GPS Satellites");
        GpsDirectory.hrp.put(Integer.valueOf(9), "GPS Status");
        GpsDirectory.hrp.put(Integer.valueOf(10), "GPS Measure Mode");
        GpsDirectory.hrp.put(Integer.valueOf(11), "GPS DOP");
        GpsDirectory.hrp.put(Integer.valueOf(12), "GPS Speed Ref");
        GpsDirectory.hrp.put(Integer.valueOf(13), "GPS Speed");
        GpsDirectory.hrp.put(Integer.valueOf(14), "GPS Track Ref");
        GpsDirectory.hrp.put(Integer.valueOf(15), "GPS Track");
        GpsDirectory.hrp.put(Integer.valueOf(16), "GPS Img Direction Ref");
        GpsDirectory.hrp.put(Integer.valueOf(17), "GPS Img Direction");
        GpsDirectory.hrp.put(Integer.valueOf(18), "GPS Map Datum");
        GpsDirectory.hrp.put(Integer.valueOf(19), "GPS Dest Latitude Ref");
        GpsDirectory.hrp.put(Integer.valueOf(20), "GPS Dest Latitude");
        GpsDirectory.hrp.put(Integer.valueOf(21), "GPS Dest Longitude Ref");
        GpsDirectory.hrp.put(Integer.valueOf(22), "GPS Dest Longitude");
        GpsDirectory.hrp.put(Integer.valueOf(23), "GPS Dest Bearing Ref");
        GpsDirectory.hrp.put(Integer.valueOf(24), "GPS Dest Bearing");
        GpsDirectory.hrp.put(Integer.valueOf(25), "GPS Dest Distance Ref");
        GpsDirectory.hrp.put(Integer.valueOf(26), "GPS Dest Distance");
        GpsDirectory.hrp.put(Integer.valueOf(27), "GPS Processing Method");
        GpsDirectory.hrp.put(Integer.valueOf(28), "GPS Area Information");
        GpsDirectory.hrp.put(Integer.valueOf(29), "GPS Date Stamp");
        GpsDirectory.hrp.put(Integer.valueOf(30), "GPS Differential");
    }

    @Override  // com.drew.metadata.Directory
    public HashMap cdd() {
    }

    public GeoLocation ceZ() {
    }

    public Date cfa() {
    }

    @Override  // com.drew.metadata.Directory
    public String getName() {
    }
}

