package com.dji.industry.pilot.ppe.model;

public class PPEPoint {
    private double altitude;
    private int flag;
    private double latitude;
    private double longitude;

    public PPEPoint(double f, double f1) {
        this.flag = -1;
        this.latitude = f;
        this.longitude = f1;
    }

    public PPEPoint(double f, double f1, double f2, int v) {
    }

    public double getAltitude() {
    }

    public int getFlag() {
    }

    public double getLatitude() {
    }

    public double getLongitude() {
    }

    public void setAltitude(double f) {
    }

    public void setFlag(int v) {
        this.flag = v;
    }

    public void setLatitude(double f) {
    }

    public void setLongitude(double f) {
    }

    @Override
    public String toString() {
    }
}

