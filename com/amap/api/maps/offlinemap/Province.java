package com.amap.api.maps.offlinemap;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class Province implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private String b;
    private String c;
    private String d;

    static {
    }

    public Province() {
    }

    public Province(Parcel parcel0) {
        this.a = "";
        this.d = "";
        this.a = parcel0.readString();
        this.b = parcel0.readString();
        this.c = parcel0.readString();
        this.d = parcel0.readString();
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getJianpin() {
    }

    public String getPinyin() {
    }

    public String getProvinceCode() {
    }

    public String getProvinceName() {
    }

    public void setJianpin(String s) {
    }

    public void setPinyin(String s) {
    }

    public void setProvinceCode(String s) {
    }

    public void setProvinceName(String s) {
        this.a = s;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.maps.offlinemap.Province.1 implements Parcelable.Creator {
        public Province a(Parcel parcel0) {
            return new Province(parcel0);
        }

        public Province[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

