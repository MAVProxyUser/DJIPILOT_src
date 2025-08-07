package com.dji.industry.pilot.data.repository.object;

import com.drew.lang.GeoLocation;
import java.io.File;
import java.util.Date;
import java.util.Locale;
import java.util.Set;

class MetadataItem {
    public static final int ORIENTATION_NORMAL;
    public static final int ORIENTATION_ROTATE_180;
    public static final int ORIENTATION_ROTATE_270;
    public static final int ORIENTATION_ROTATE_90;
    private static Set cSt;
    private String cSu;
    private String cSv;
    private String cSw;
    private String cSx;
    private Date cSy;
    private GeoLocation cSz;
    private int height;
    private String model;
    private int orientation;
    private int width;

    static {
    }

    MetadataItem(File file0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwww(Date date0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeoLocation geoLocation0) {
    }

    Date aip() {
    }

    public GeoLocation aiq() {
    }

    public String air() {
    }

    String ais() {
    }

    String ait() {
    }

    public String aiu() {
    }

    private String aiv() {
    }

    private String aiw() {
        return this.cSw == null ? null : String.format(Locale.US, "ISO-%s", this.cSw);
    }

    private String aix() {
        return this.cSx == null ? null : String.format(Locale.US, "%ss", this.cSx);
    }

    public void fm(String s) {
    }

    private void fn(String s) {
    }

    private void fo(String s) {
    }

    private void fp(String s) {
    }

    public int getHeight() {
    }

    public int getOrientation() {
        return this.orientation;
    }

    private int getWidth() {
        return this.width;
    }

    public void setHeight(int v) {
    }

    private void setModel(String s) {
    }

    public void setOrientation(int v) {
    }

    private void setWidth(int v) {
    }
}

