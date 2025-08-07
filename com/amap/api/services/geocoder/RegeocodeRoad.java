package com.amap.api.services.geocoder;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

public final class RegeocodeRoad implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private String b;
    private float c;
    private String d;
    private LatLonPoint e;

    static {
    }

    public RegeocodeRoad() {
    }

    private RegeocodeRoad(Parcel parcel0) {
    }

    RegeocodeRoad(Parcel parcel0, com.amap.api.services.geocoder.RegeocodeRoad.1 regeocodeRoad$10) {
        this(parcel0);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public String getDirection() {
    }

    public float getDistance() {
        return this.c;
    }

    public String getId() {
    }

    public LatLonPoint getLatLngPoint() {
    }

    public String getName() {
    }

    public void setDirection(String s) {
    }

    public void setDistance(float f) {
        this.c = f;
    }

    public void setId(String s) {
    }

    public void setLatLngPoint(LatLonPoint latLonPoint0) {
        this.e = latLonPoint0;
    }

    public void setName(String s) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.geocoder.RegeocodeRoad.1 implements Parcelable.Creator {
        public RegeocodeRoad a(Parcel parcel0) {
        }

        public RegeocodeRoad[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

