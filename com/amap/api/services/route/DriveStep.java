package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.List;

public class DriveStep implements Parcelable {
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

    public DriveStep() {
    }

    public DriveStep(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public String getAction() {
        return this.j;
    }

    public String getAssistantAction() {
    }

    public float getDistance() {
    }

    public float getDuration() {
    }

    public String getInstruction() {
        return this.a;
    }

    public String getOrientation() {
    }

    public List getPolyline() {
    }

    public String getRoad() {
    }

    public List getRouteSearchCityList() {
    }

    public List getTMCs() {
    }

    public float getTollDistance() {
    }

    public String getTollRoad() {
        return this.g;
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
        this.l = list0;
    }

    public void setTMCs(List list0) {
        this.m = list0;
    }

    public void setTollDistance(float f) {
    }

    public void setTollRoad(String s) {
    }

    public void setTolls(float f) {
        this.e = f;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.route.DriveStep.1 implements Parcelable.Creator {
        com.amap.api.services.route.DriveStep.1() {
            super();
        }

        public DriveStep a(Parcel parcel0) {
            return new DriveStep(parcel0);
        }

        public DriveStep[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

