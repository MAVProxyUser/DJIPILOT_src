package com.amap.api.maps.model;

import android.os.Parcel;
import android.os.Parcelable;

public final class LatLng implements Parcelable, Cloneable {
    public static final LatLngCreator CREATOR;
    public final double latitude;
    public final double longitude;

    static {
    }

    public LatLng(double f, double f1) {
    }

    public LatLng(double f, double f1, boolean z) {
    }

    public LatLng clone() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return this.clone();
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
        long v = Double.doubleToLongBits(this.latitude);
        long v1 = Double.doubleToLongBits(this.longitude);
        return (((int)(v ^ v >>> 0x20)) + 0x1F) * 0x1F + ((int)(v1 ^ v1 >>> 0x20));
    }

    @Override
    public String toString() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

