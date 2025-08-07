package com.dji.industry.pilot.data.model;

import android.text.TextUtils;
import java.util.ArrayList;

public class AircraftRecord implements Comparable {
    public static boolean cLq;
    public static boolean cLr;
    public static final boolean cLs;
    public static final String cLt;
    public static final String cLu;
    public FlightOverviewModel cLv;
    public final ArrayList cLw;

    static {
    }

    public AircraftRecord() {
        this.cLv = null;
        this.cLv = new FlightOverviewModel();
        this.cLw = new ArrayList();
    }

    public static boolean Wwwwwwwwwwwwwwwww(String s, boolean z) {
    }

    public static String Wwwwwwwwwwwwwwwwww(String s, boolean z) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, int v1) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, int v1) {
        if(s == s1) {
            return true;
        }
        if(s != null && s1 != null) {
            String s2 = AircraftRecord.Wwwwwwwwwwwwwwwwww(s, false);
            String s3 = AircraftRecord.Wwwwwwwwwwwwwwwwww(s1, false);
            return s2.equals(s3) ? true : v == v1 && ((s2.contains(s3)) || (s3.contains(s2)));
        }
        return false;
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, boolean z, int v) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftRecord aircraftRecord0) {
    }

    @Override
    public int compareTo(Object object0) {
    }

    public static boolean eC(String s) {
        if(!TextUtils.isEmpty(s)) {
            int v = s.length();
            boolean z = true;
            for(int v1 = 0; v1 < v; ++v1) {
                if(0x30 != s.charAt(v1)) {
                    z = false;
                }
            }
            return z;
        }
        return false;
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    public void removeItem(int v) {
    }

    public void reset() {
    }
}

