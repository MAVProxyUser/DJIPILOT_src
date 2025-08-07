package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class District implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private String b;

    static {
    }

    public District() {
    }

    public District(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public String getDistrictAdcode() {
    }

    public String getDistrictName() {
    }

    public void setDistrictAdcode(String s) {
    }

    public void setDistrictName(String s) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.route.District.1 implements Parcelable.Creator {
        public District a(Parcel parcel0) {
            return new District(parcel0);
        }

        public District[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

