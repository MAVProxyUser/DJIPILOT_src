package com.amap.api.maps.offlinemap;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public class OfflineMapCity extends City {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private long b;
    private int c;
    private String d;
    private int e;

    static {
    }

    public OfflineMapCity() {
    }

    public OfflineMapCity(Parcel parcel0) {
    }

    @Override  // com.amap.api.maps.offlinemap.City
    public int describeContents() {
    }

    public long getSize() {
    }

    public int getState() {
        return this.c;
    }

    public String getUrl() {
    }

    public String getVersion() {
    }

    public int getcompleteCode() {
    }

    public void setCompleteCode(int v) {
    }

    public void setSize(long v) {
        this.b = v;
    }

    public void setState(int v) {
    }

    public void setUrl(String s) {
    }

    public void setVersion(String s) {
    }

    @Override  // com.amap.api.maps.offlinemap.City
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.maps.offlinemap.OfflineMapCity.1 implements Parcelable.Creator {
        public OfflineMapCity a(Parcel parcel0) {
        }

        public OfflineMapCity[] a(int v) {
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

