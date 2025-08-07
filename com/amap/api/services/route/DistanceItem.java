package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class DistanceItem implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public final int ERROR_CODE_NOT_IN_CHINA;
    public final int ERROR_CODE_NO_DRIVE;
    public final int ERROR_CODE_TOO_FAR;
    private int a;
    private int b;
    private float c;
    private float d;
    private String e;
    private int f;

    static {
    }

    public DistanceItem() {
    }

    protected DistanceItem(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public int getDestId() {
        return this.b;
    }

    public float getDistance() {
    }

    public float getDuration() {
    }

    public int getErrorCode() {
    }

    public String getErrorInfo() {
    }

    public int getOriginId() {
        return this.a;
    }

    public void setDestId(int v) {
    }

    public void setDistance(float f) {
    }

    public void setDuration(float f) {
    }

    public void setErrorCode(int v) {
        this.f = v;
    }

    public void setErrorInfo(String s) {
    }

    public void setOriginId(int v) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.route.DistanceItem.1 implements Parcelable.Creator {
        public DistanceItem a(Parcel parcel0) {
        }

        public DistanceItem[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

