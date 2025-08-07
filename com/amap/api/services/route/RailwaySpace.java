package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class RailwaySpace implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private float b;

    static {
    }

    protected RailwaySpace(Parcel parcel0) {
    }

    public RailwaySpace(String s, float f) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public String getCode() {
    }

    public float getCost() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.a);
        parcel0.writeFloat(this.b);
    }

    final class com.amap.api.services.route.RailwaySpace.1 implements Parcelable.Creator {
        public RailwaySpace a(Parcel parcel0) {
        }

        public RailwaySpace[] a(int v) {
            return new RailwaySpace[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.a(v);
        }
    }

}

