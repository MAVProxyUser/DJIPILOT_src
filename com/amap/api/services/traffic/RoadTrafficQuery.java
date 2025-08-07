package com.amap.api.services.traffic;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class RoadTrafficQuery extends a implements Parcelable, Cloneable {
    public static final Parcelable.Creator CREATOR;
    private String b;
    private String c;

    static {
    }

    protected RoadTrafficQuery(Parcel parcel0) {
    }

    public RoadTrafficQuery(String s, String s1, int v) {
        this.b = s;
        this.c = s1;
        this.a = v;
    }

    public RoadTrafficQuery clone() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public String getAdCode() {
    }

    @Override  // com.amap.api.services.traffic.a
    public int getLevel() {
    }

    public String getName() {
    }

    public void setAdCode(String s) {
    }

    @Override  // com.amap.api.services.traffic.a
    public void setLevel(int v) {
    }

    public void setName(String s) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.traffic.RoadTrafficQuery.1 implements Parcelable.Creator {
        public RoadTrafficQuery a(Parcel parcel0) {
            return new RoadTrafficQuery(parcel0);
        }

        public RoadTrafficQuery[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

