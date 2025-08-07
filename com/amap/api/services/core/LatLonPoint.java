package com.amap.api.services.core;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class LatLonPoint implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private double a;
    private double b;

    static {
    }

    public LatLonPoint(double f, double f1) {
    }

    protected LatLonPoint(Parcel parcel0) {
    }

    public LatLonPoint copy() {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(this.getClass() != object0.getClass()) {
            return false;
        }
        return Double.doubleToLongBits(this.a) != Double.doubleToLongBits(((LatLonPoint)object0).a) ? false : Double.doubleToLongBits(this.b) == Double.doubleToLongBits(((LatLonPoint)object0).b);
    }

    public double getLatitude() {
    }

    public double getLongitude() {
        return this.b;
    }

    @Override
    public int hashCode() {
    }

    public void setLatitude(double f) {
    }

    public void setLongitude(double f) {
    }

    @Override
    public String toString() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.core.LatLonPoint.1 implements Parcelable.Creator {
        public LatLonPoint a(Parcel parcel0) {
        }

        public LatLonPoint[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.a(parcel0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.a(v);
        }
    }

}

