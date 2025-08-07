package com.amap.api.maps.offlinemap;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import java.util.ArrayList;

public class OfflineMapProvince extends Province {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private int b;
    private long c;
    private String d;
    private int e;
    private ArrayList f;

    static {
    }

    public OfflineMapProvince() {
    }

    public OfflineMapProvince(Parcel parcel0) {
    }

    @Override  // com.amap.api.maps.offlinemap.Province
    public int describeContents() {
    }

    public ArrayList getCityList() {
    }

    public ArrayList getDownloadedCityList() {
    }

    public long getSize() {
    }

    public int getState() {
    }

    public String getUrl() {
    }

    public String getVersion() {
        return this.d;
    }

    public int getcompleteCode() {
    }

    public void setCityList(ArrayList arrayList0) {
    }

    public void setCompleteCode(int v) {
    }

    public void setSize(long v) {
    }

    public void setState(int v) {
    }

    public void setUrl(String s) {
    }

    public void setVersion(String s) {
    }

    @Override  // com.amap.api.maps.offlinemap.Province
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.maps.offlinemap.OfflineMapProvince.1 implements Parcelable.Creator {
        com.amap.api.maps.offlinemap.OfflineMapProvince.1() {
            super();
        }

        public OfflineMapProvince a(Parcel parcel0) {
        }

        public OfflineMapProvince[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

