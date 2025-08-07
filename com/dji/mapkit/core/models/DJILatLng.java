package com.dji.mapkit.core.models;

public class DJILatLng {
    public static final float ACCURACY_GPS_FINE;
    private static final String TAG;
    public float accuracy;
    public double altitude;
    private static final double gUA;
    public long gUB;
    public double latitude;
    public double longitude;
    public long time;

    static {
    }

    public DJILatLng(double f, double f1) {
    }

    public DJILatLng(double f, double f1, double f2) {
    }

    public DJILatLng(double f, double f1, double f2, float f3) {
    }

    public DJILatLng(double f, double f1, double f2, float f3, long v) {
    }

    public DJILatLng(double f, double f1, double f2, float f3, long v, long v1) {
    }

    public DJILatLng(DJILatLng dJILatLng0) {
        this(dJILatLng0.latitude, dJILatLng0.longitude, dJILatLng0.altitude, dJILatLng0.accuracy, dJILatLng0.time, dJILatLng0.gUB);
    }

    @Override
    public boolean equals(Object object0) {
    }

    public float getAccuracy() {
    }

    public double getAltitude() {
        return this.altitude;
    }

    public long getElapsedRealtimeNanos() {
    }

    public double getLatitude() {
    }

    public double getLongitude() {
    }

    public long getTime() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isAvailable() {
    }

    public static boolean isFineAccuracy(float f, float f1) {
    }

    public boolean isFineAccuracy() {
    }

    public boolean isFineAccuracy(float f) {
    }

    public static DJILatLng mU(String s) {
    }

    public void setAccuracy(float f) {
    }

    public void setElapsedRealtimeNanos(long v) {
    }

    public void setLatitude(double f) {
    }

    public void setLongitude(double f) {
    }

    public void setTime(long v) {
    }

    @Override
    public String toString() {
    }
}

