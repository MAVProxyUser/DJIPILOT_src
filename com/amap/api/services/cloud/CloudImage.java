package com.amap.api.services.cloud;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class CloudImage implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private String b;
    private String c;

    static {
    }

    public CloudImage(Parcel parcel0) {
        this.a = parcel0.readString();
        this.b = parcel0.readString();
        this.c = parcel0.readString();
    }

    public CloudImage(String s, String s1, String s2) {
        this.a = s;
        this.b = s1;
        this.c = s2;
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public String getId() {
        return this.a;
    }

    public String getPreurl() {
    }

    public String getUrl() {
        return this.c;
    }

    public void setId(String s) {
    }

    public void setPreurl(String s) {
        this.b = s;
    }

    public void setUrl(String s) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.cloud.CloudImage.1 implements Parcelable.Creator {
        public CloudImage a(Parcel parcel0) {
        }

        public CloudImage[] a(int v) {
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

