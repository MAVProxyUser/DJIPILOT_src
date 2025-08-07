package com.mapzen.android.lost.api;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class LocationAvailability implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public static final String iqE;
    boolean iqF;

    static {
    }

    protected LocationAvailability(Parcel parcel0) {
    }

    public LocationAvailability(boolean z) {
    }

    public static LocationAvailability Wwwwwww(Intent intent0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public static boolean hasLocationAvailability(Intent intent0) {
    }

    @Override
    public int hashCode() {
    }

    public boolean isLocationAvailable() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.mapzen.android.lost.api.LocationAvailability.1 implements Parcelable.Creator {
        com.mapzen.android.lost.api.LocationAvailability.1() {
            super();
        }

        public LocationAvailability[] Cs(int v) {
        }

        public LocationAvailability Illlllllllllllllll(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.Cs(v);
        }
    }

}

