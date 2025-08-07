package com.amap.api.services.road;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

public class Road implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private String b;
    private String c;
    private float d;
    private String e;
    private LatLonPoint f;

    static {
    }

    public Road() {
    }

    protected Road(Parcel parcel0) {
    }

    public Road(String s, String s1) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public LatLonPoint getCenterPoint() {
    }

    public String getCityCode() {
    }

    public String getId() {
    }

    public String getName() {
    }

    public float getRoadWidth() {
        return this.d;
    }

    public String getType() {
        return this.e;
    }

    public void setCenterPoint(LatLonPoint latLonPoint0) {
    }

    public void setCityCode(String s) {
        this.c = s;
    }

    public void setId(String s) {
    }

    public void setName(String s) {
    }

    public void setRoadWidth(float f) {
    }

    public void setType(String s) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.road.Road.1 implements Parcelable.Creator {
        public Road a(Parcel parcel0) {
        }

        public Road[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return null;
        }
    }

}

