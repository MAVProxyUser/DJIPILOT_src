package com.mapbox.mapboxsdk.geometry;

import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class LatLng implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private double altitude;
    private double latitude;
    private double longitude;

    static {
        LatLng.CREATOR = new Parcelable.Creator() {
            public LatLng[] AO(int v) {
            }

            public LatLng Kkkk(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        };
    }

    public LatLng() {
    }

    public LatLng(double f, double f1) {
    }

    public LatLng(double f, double f1, double f2) {
        this.altitude = 0.0;
        this.setLatitude(f);
        this.setLongitude(f1);
        this.setAltitude(f2);
    }

    public LatLng(Location location0) {
        this(location0.getLatitude(), location0.getLongitude(), location0.getAltitude());
    }

    protected LatLng(Parcel parcel0) {
        this.altitude = 0.0;
        this.setLatitude(parcel0.readDouble());
        this.setLongitude(parcel0.readDouble());
        this.setAltitude(parcel0.readDouble());
    }

    public LatLng(LatLng latLng0) {
        this.altitude = 0.0;
        this.latitude = latLng0.latitude;
        this.longitude = latLng0.longitude;
        this.altitude = latLng0.altitude;
    }

    public double Wwwwwwwwwwwwwwwwwwww(LatLng latLng0) {
    }

    static double Wwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2) {
    }

    public LatLng cpX() {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public double getAltitude() {
    }

    public double getLatitude() {
    }

    public double getLongitude() {
    }

    @Override
    public int hashCode() {
    }

    public void setAltitude(double f) {
    }

    public void setLatitude(double f) {
    }

    public void setLongitude(double f) {
    }

    @Override
    public String toString() {
        return "LatLng [latitude=" + this.latitude + ", longitude=" + this.longitude + ", altitude=" + this.altitude + "]";
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

