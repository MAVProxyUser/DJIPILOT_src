package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.List;

public class TruckStep implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private String b;
    private String c;
    private float d;
    private float e;
    private float f;
    private String g;
    private float h;
    private List i;
    private String j;
    private String k;
    private List l;
    private List m;

    static {
    }

    public TruckStep() {
    }

    protected TruckStep(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAction() {
    }

    public String getAssistantAction() {
        return this.k;
    }

    public float getDistance() {
    }

    public float getDuration() {
    }

    public String getInstruction() {
    }

    public String getOrientation() {
    }

    public List getPolyline() {
    }

    public String getRoad() {
        return this.c;
    }

    public List getRouteSearchCityList() {
        return this.l;
    }

    public List getTMCs() {
    }

    public float getTollDistance() {
    }

    public String getTollRoad() {
    }

    public float getTolls() {
    }

    public void setAction(String s) {
        this.j = s;
    }

    public void setAssistantAction(String s) {
    }

    public void setDistance(float f) {
    }

    public void setDuration(float f) {
    }

    public void setInstruction(String s) {
    }

    public void setOrientation(String s) {
    }

    public void setPolyline(List list0) {
    }

    public void setRoad(String s) {
    }

    public void setRouteSearchCityList(List list0) {
    }

    public void setTMCs(List list0) {
    }

    public void setTollDistance(float f) {
    }

    public void setTollRoad(String s) {
    }

    public void setTolls(float f) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.a);
        parcel0.writeString(this.b);
        parcel0.writeString(this.c);
        parcel0.writeFloat(this.d);
        parcel0.writeFloat(this.e);
        parcel0.writeFloat(this.f);
        parcel0.writeString(this.g);
        parcel0.writeFloat(this.h);
        parcel0.writeTypedList(this.i);
        parcel0.writeString(this.j);
        parcel0.writeString(this.k);
        parcel0.writeTypedList(this.l);
        parcel0.writeTypedList(this.m);
    }

    final class com.amap.api.services.route.TruckStep.1 implements Parcelable.Creator {
        com.amap.api.services.route.TruckStep.1() {
            super();
        }

        public TruckStep a(Parcel parcel0) {
        }

        public TruckStep[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

