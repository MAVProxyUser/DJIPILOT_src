package com.drew.metadata.exif;

import com.drew.metadata.TagDescriptor;

public class GpsDescriptor extends TagDescriptor {
    public GpsDescriptor(GpsDirectory gpsDirectory0) {
    }

    private String ceN() {
    }

    public String ceO() {
    }

    public String ceP() {
    }

    public String ceQ() {
    }

    public String ceR() {
        String s = ((GpsDirectory)this.hrk).getString(25);
        if(s == null) {
            return null;
        }
        String s1 = s.trim();
        if("K".equalsIgnoreCase(s1)) {
            return "kilometers";
        }
        if("M".equalsIgnoreCase(s1)) {
            return "miles";
        }
        return "N".equalsIgnoreCase(s1) ? "knots" : "Unknown (" + s1 + ")";
    }

    public String ceS() {
    }

    public String ceT() {
    }

    public String ceU() {
    }

    public String ceV() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(5, new String[]{"Sea level", "Below sea level"});
    }

    public String ceW() {
    }

    public String ceX() {
    }

    public String ceY() {
    }

    @Override  // com.drew.metadata.TagDescriptor
    public String zL(int v) {
    }

    public String zW(int v) {
    }

    public String zX(int v) {
    }
}

