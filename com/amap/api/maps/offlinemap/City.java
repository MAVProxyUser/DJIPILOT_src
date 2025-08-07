package com.amap.api.maps.offlinemap;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class City implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;

    static {
    }

    public City() {
    }

    public City(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public String getAdcode() {
    }

    public String getCity() {
    }

    public String getCode() {
    }

    public String getJianpin() {
    }

    public String getPinyin() {
        return this.d;
    }

    public void setAdcode(String s) {
    }

    public void setCity(String s) {
    }

    public void setCode(String s) {
    }

    public void setJianpin(String s) {
        this.c = s;
    }

    public void setPinyin(String s) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.a);
        parcel0.writeString(this.b);
        parcel0.writeString(this.c);
        parcel0.writeString(this.d);
        parcel0.writeString(this.e);
    }

    final class com.amap.api.maps.offlinemap.City.1 implements Parcelable.Creator {
        com.amap.api.maps.offlinemap.City.1() {
            super();
        }

        public City a(Parcel parcel0) {
        }

        public City[] a(int v) {
            return new City[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

