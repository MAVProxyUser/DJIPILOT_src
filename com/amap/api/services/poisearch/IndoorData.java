package com.amap.api.services.poisearch;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class IndoorData implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private int b;
    private String c;

    static {
    }

    protected IndoorData(Parcel parcel0) {
    }

    public IndoorData(String s, int v, String s1) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public int getFloor() {
    }

    public String getFloorName() {
    }

    public String getPoiId() {
    }

    public void setFloor(int v) {
    }

    public void setFloorName(String s) {
    }

    public void setPoiId(String s) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.poisearch.IndoorData.1 implements Parcelable.Creator {
        public IndoorData a(Parcel parcel0) {
        }

        public IndoorData[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

