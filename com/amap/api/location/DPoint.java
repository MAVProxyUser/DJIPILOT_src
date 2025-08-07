package com.amap.api.location;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class DPoint implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private double a;
    private double b;

    static {
    }

    public DPoint() {
        this.a = 0.0;
        this.b = 0.0;
    }

    public DPoint(double f, double f1) {
        this.a = 0.0;
        this.b = 0.0;
        if((f1 > 180.0)) {
            f1 = 180.0;
        }
        if((f1 < -180.0)) {
            f1 = -180.0;
        }
        if((f > 90.0)) {
            f = 90.0;
        }
        if((f < -90.0)) {
            f = -90.0;
        }
        this.a = f1;
        this.b = f;
    }

    protected DPoint(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public double getLatitude() {
    }

    public double getLongitude() {
    }

    @Override
    public int hashCode() {
    }

    public void setLatitude(double f) {
    }

    public void setLongitude(double f) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.location.DPoint.1 implements Parcelable.Creator {
        @Override  // android.os.Parcelable$Creator
        public final Object createFromParcel(Parcel parcel0) {
            return new DPoint(parcel0);
        }

        @Override  // android.os.Parcelable$Creator
        public final Object[] newArray(int v) {
        }
    }

}

