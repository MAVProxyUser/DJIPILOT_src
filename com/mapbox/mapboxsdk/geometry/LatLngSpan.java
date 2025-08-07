package com.mapbox.mapboxsdk.geometry;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class LatLngSpan implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private double iaT;
    private double iaU;

    static {
    }

    public LatLngSpan(double f, double f1) {
    }

    private LatLngSpan(Parcel parcel0) {
    }

    LatLngSpan(Parcel parcel0, com.mapbox.mapboxsdk.geometry.LatLngSpan.1 latLngSpan$10) {
        this(parcel0);
    }

    public void Kkkkkkk(double f) {
    }

    public void Kkkkkkkk(double f) {
    }

    public double cqj() {
        return this.iaT;
    }

    public double cqk() {
        return this.iaU;
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return (object0 instanceof LatLngSpan) ? this.iaU == ((LatLngSpan)object0).cqk() && this.iaT == ((LatLngSpan)object0).cqj() : false;
    }

    @Override
    public int hashCode() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.mapbox.mapboxsdk.geometry.LatLngSpan.1 implements Parcelable.Creator {
        com.mapbox.mapboxsdk.geometry.LatLngSpan.1() {
            super();
        }

        public LatLngSpan[] AR(int v) {
        }

        public LatLngSpan Illllllllllllllllllllllll(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.Illllllllllllllllllllllll(parcel0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.AR(v);
        }
    }

}

