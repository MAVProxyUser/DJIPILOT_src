package com.amap.api.services.road;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public final class Crossroad extends Road implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private float a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;

    static {
    }

    public Crossroad() {
    }

    private Crossroad(Parcel parcel0) {
    }

    Crossroad(Parcel parcel0, com.amap.api.services.road.Crossroad.1 crossroad$10) {
    }

    @Override  // com.amap.api.services.road.Road, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getDirection() {
    }

    public float getDistance() {
    }

    public String getFirstRoadId() {
    }

    public String getFirstRoadName() {
        return this.d;
    }

    public String getSecondRoadId() {
        return this.e;
    }

    public String getSecondRoadName() {
    }

    public void setDirection(String s) {
    }

    public void setDistance(float f) {
    }

    public void setFirstRoadId(String s) {
    }

    public void setFirstRoadName(String s) {
    }

    public void setSecondRoadId(String s) {
    }

    public void setSecondRoadName(String s) {
    }

    @Override  // com.amap.api.services.road.Road, android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.road.Crossroad.1 implements Parcelable.Creator {
        public Crossroad a(Parcel parcel0) {
        }

        public Crossroad[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

