package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class Path implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private float a;
    private long b;

    static {
    }

    public Path() {
    }

    public Path(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public float getDistance() {
    }

    public long getDuration() {
    }

    public void setDistance(float f) {
    }

    public void setDuration(long v) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.route.Path.1 implements Parcelable.Creator {
        public Path a(Parcel parcel0) {
        }

        public Path[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

