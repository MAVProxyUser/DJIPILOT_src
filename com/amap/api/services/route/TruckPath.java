package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.List;

public class TruckPath implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private float a;
    private long b;
    private String c;
    private float d;
    private float e;
    private int f;
    private int g;
    private List h;

    static {
    }

    public TruckPath() {
    }

    protected TruckPath(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public float getDistance() {
    }

    public long getDuration() {
    }

    public int getRestriction() {
    }

    public List getSteps() {
    }

    public String getStrategy() {
        return this.c;
    }

    public float getTollDistance() {
    }

    public float getTolls() {
    }

    public int getTotalTrafficlights() {
    }

    public void setDistance(float f) {
    }

    public void setDuration(long v) {
    }

    public void setRestriction(int v) {
    }

    public void setSteps(List list0) {
        this.h = list0;
    }

    public void setStrategy(String s) {
    }

    public void setTollDistance(float f) {
        this.e = f;
    }

    public void setTolls(float f) {
    }

    public void setTotalTrafficlights(int v) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.route.TruckPath.1 implements Parcelable.Creator {
        public TruckPath a(Parcel parcel0) {
            return new TruckPath(parcel0);
        }

        public TruckPath[] a(int v) {
            return new TruckPath[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.a(parcel0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

