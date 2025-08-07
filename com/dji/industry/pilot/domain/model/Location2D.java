package com.dji.industry.pilot.domain.model;

public class Location2D {
    public static final float ACCURACY_GPS_FINE;
    public float accuracy;
    public static final double dna;
    public double latitude;
    public double longitude;

    public Location2D(double f, double f1) {
    }

    public static boolean Wwwwwwwwwwwwwwwwww(double f, double f1) {
    }

    public boolean Wwwwwwwwwwwwwwwwwww(double f, double f1) {
        return Math.abs(this.latitude - f) >= 0.000001 || Math.abs(this.longitude - f1) >= 0.000001;
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location2D location2D0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public static Location2D gA(String s) {
    }

    public float getAccuracy() {
    }

    public double getLatitude() {
    }

    public double getLongitude() {
    }

    public boolean isAvailable() {
    }

    public static boolean isFineAccuracy(float f, float f1) {
        return ((0.0f < f)) && ((f <= f1));
    }

    public boolean isFineAccuracy() {
        return this.isFineAccuracy(16.0f);
    }

    public boolean isFineAccuracy(float f) {
    }

    public void setAccuracy(float f) {
    }

    public void setLatitude(double f) {
    }

    public void setLongitude(double f) {
    }

    @Override
    public String toString() {
    }
}

