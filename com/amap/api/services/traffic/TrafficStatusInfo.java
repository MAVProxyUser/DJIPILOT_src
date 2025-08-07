package com.amap.api.services.traffic;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.List;

public class TrafficStatusInfo implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private String b;
    private String c;
    private int d;
    private float e;
    private String f;
    private List g;

    static {
    }

    public TrafficStatusInfo() {
    }

    protected TrafficStatusInfo(Parcel parcel0) {
        this.a = parcel0.readString();
        this.b = parcel0.readString();
        this.c = parcel0.readString();
        this.d = parcel0.readInt();
        this.e = parcel0.readFloat();
        this.f = parcel0.readString();
        this.g = parcel0.readArrayList(TrafficStatusInfo.class.getClassLoader());
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public int getAngle() {
    }

    public List getCoordinates() {
    }

    public String getDirection() {
    }

    public String getLcodes() {
    }

    public String getName() {
    }

    public float getSpeed() {
    }

    public String getStatus() {
    }

    public void setAngle(int v) {
    }

    public void setCoordinates(List list0) {
        this.g = list0;
    }

    public void setDirection(String s) {
    }

    public void setLcodes(String s) {
    }

    public void setName(String s) {
    }

    public void setSpeed(float f) {
        this.e = f;
    }

    public void setStatus(String s) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.traffic.TrafficStatusInfo.1 implements Parcelable.Creator {
        public TrafficStatusInfo a(Parcel parcel0) {
        }

        public TrafficStatusInfo[] a(int v) {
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

