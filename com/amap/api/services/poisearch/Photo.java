package com.amap.api.services.poisearch;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public final class Photo implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private String b;

    static {
    }

    public Photo() {
    }

    public Photo(Parcel parcel0) {
    }

    public Photo(String s, String s1) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public String getTitle() {
    }

    public String getUrl() {
        return this.b;
    }

    public void setTitle(String s) {
    }

    public void setUrl(String s) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.poisearch.Photo.1 implements Parcelable.Creator {
        com.amap.api.services.poisearch.Photo.1() {
            super();
        }

        public Photo a(Parcel parcel0) {
        }

        public Photo[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

