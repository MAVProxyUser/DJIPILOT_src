package com.dji.industry.pilot.flightbase.setting.rtk.advanced;

import dji.common.flightcontroller.LocationCoordinate3D;

public class RtkChkCommonCoordinateEntity {
    protected float erH;
    private boolean erI;
    protected double mLatitude;
    protected double mLongitude;
    protected String mName;

    public RtkChkCommonCoordinateEntity(String s, double f, double f1, float f2) {
    }

    public RtkChkCommonCoordinateEntity(String s, double f, double f1, float f2, boolean z) {
    }

    public boolean In() {
    }

    public LocationCoordinate3D aMd() {
    }

    public float getAltitude() {
    }

    public double getLatitude() {
    }

    public double getLongitude() {
    }

    public String getName() {
        return this.mName;
    }

    public void p(boolean z) {
    }

    public void setAltitude(float f) {
    }

    public void setLatitude(double f) {
    }

    public void setLongitude(double f) {
    }

    public void setName(String s) {
    }
}

