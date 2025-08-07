package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

public class TimeInfosElement implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    int a;
    float b;
    float c;
    int d;
    private List e;

    static {
    }

    public TimeInfosElement() {
        this.e = new ArrayList();
    }

    public TimeInfosElement(Parcel parcel0) {
        this.e = new ArrayList();
        this.a = parcel0.readInt();
        this.b = parcel0.readFloat();
        this.c = parcel0.readFloat();
        this.d = parcel0.readInt();
        this.e = parcel0.createTypedArrayList(TMC.CREATOR);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public float getDuration() {
    }

    public int getPathindex() {
    }

    public int getRestriction() {
    }

    public List getTMCs() {
    }

    public float getTolls() {
    }

    public void setDuration(float f) {
    }

    public void setPathindex(int v) {
    }

    public void setRestriction(int v) {
    }

    public void setTMCs(List list0) {
    }

    public void setTolls(float f) {
        this.c = f;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.route.TimeInfosElement.1 implements Parcelable.Creator {
        public TimeInfosElement a(Parcel parcel0) {
        }

        public TimeInfosElement[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

