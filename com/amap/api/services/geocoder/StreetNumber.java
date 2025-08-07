package com.amap.api.services.geocoder;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

public final class StreetNumber implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private String b;
    private LatLonPoint c;
    private String d;
    private float e;

    static {
    }

    public StreetNumber() {
    }

    private StreetNumber(Parcel parcel0) {
    }

    StreetNumber(Parcel parcel0, com.amap.api.services.geocoder.StreetNumber.1 streetNumber$10) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public String getDirection() {
        return this.d;
    }

    public float getDistance() {
    }

    public LatLonPoint getLatLonPoint() {
    }

    public String getNumber() {
    }

    public String getStreet() {
        return this.a;
    }

    public void setDirection(String s) {
        this.d = s;
    }

    public void setDistance(float f) {
    }

    public void setLatLonPoint(LatLonPoint latLonPoint0) {
    }

    public void setNumber(String s) {
    }

    public void setStreet(String s) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.geocoder.StreetNumber.1 implements Parcelable.Creator {
        public StreetNumber a(Parcel parcel0) {
        }

        public StreetNumber[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

