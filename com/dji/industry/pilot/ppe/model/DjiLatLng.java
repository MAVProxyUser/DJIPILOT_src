package com.dji.industry.pilot.ppe.model;

public class DjiLatLng implements Cloneable {
    public static final float ACCURACY_GPS_FINE;
    public float accuracy;
    public Integer action;
    public float altitude;
    public Integer cameraAction;
    public Float gimbalPitch;
    public double latitude;
    public double longitude;
    public Double offset;
    public Double radius;
    public float yaw;

    public DjiLatLng(double f, double f1) {
    }

    public DjiLatLng(double f, double f1, float f2) {
        this(f, f1, f2, 0.0f);
    }

    public DjiLatLng(double f, double f1, float f2, float f3) {
    }

    public DjiLatLng(double f, double f1, float f2, float f3, Double double0) {
    }

    public DjiLatLng(double f, double f1, float f2, float f3, Double double0, float f4, Float float0, int v) {
    }

    public DjiLatLng(double f, double f1, int v) {
    }

    public DjiLatLng(DjiLatLng djiLatLng0, Double double0) {
    }

    public boolean _equals(DjiLatLng djiLatLng0) {
    }

    public DjiLatLng clone() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Integer getCameraAction() {
        return this.cameraAction;
    }

    public Float getGimbalPitch() {
    }

    public float getYaw() {
        return this.yaw;
    }

    public boolean isAvailable() {
    }

    public static boolean isFineAccuracy(float f, float f1) {
    }

    public boolean isFineAccuracy() {
    }

    public boolean isFineAccuracy(float f) {
    }

    public void setCameraAction(Integer integer0) {
    }

    public void setGimbalPitch(Float float0) {
    }

    public void setYaw(float f) {
    }

    public String toJsonString() {
    }

    @Override
    public String toString() {
    }

    public static DjiLatLng valueOf(String s) {
    }
}

