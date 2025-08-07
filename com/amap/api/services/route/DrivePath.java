package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.List;

public class DrivePath extends Path implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private float b;
    private float c;
    private int d;
    private List e;
    private int f;

    static {
    }

    public DrivePath() {
    }

    public DrivePath(Parcel parcel0) {
    }

    @Override  // com.amap.api.services.route.Path, android.os.Parcelable
    public int describeContents() {
    }

    public int getRestriction() {
    }

    public List getSteps() {
    }

    public String getStrategy() {
    }

    public float getTollDistance() {
    }

    public float getTolls() {
        return this.b;
    }

    public int getTotalTrafficlights() {
    }

    public void setRestriction(int v) {
    }

    public void setSteps(List list0) {
    }

    public void setStrategy(String s) {
    }

    public void setTollDistance(float f) {
    }

    public void setTolls(float f) {
    }

    public void setTotalTrafficlights(int v) {
        this.d = v;
    }

    @Override  // com.amap.api.services.route.Path, android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        super.writeToParcel(parcel0, v);
        parcel0.writeString(this.a);
        parcel0.writeFloat(this.b);
        parcel0.writeFloat(this.c);
        parcel0.writeTypedList(this.e);
        parcel0.writeInt(this.d);
    }

    final class com.amap.api.services.route.DrivePath.1 implements Parcelable.Creator {
        public DrivePath a(Parcel parcel0) {
        }

        public DrivePath[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

