package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class Railway implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private String b;

    static {
    }

    public Railway() {
    }

    protected Railway(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public String getID() {
    }

    public String getName() {
    }

    public void setID(String s) {
    }

    public void setName(String s) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.a);
        parcel0.writeString(this.b);
    }

    final class com.amap.api.services.route.Railway.1 implements Parcelable.Creator {
        public Railway a(Parcel parcel0) {
        }

        public Railway[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

