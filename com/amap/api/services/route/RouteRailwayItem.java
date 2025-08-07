package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

public class RouteRailwayItem extends Railway implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private String b;
    private float c;
    private String d;
    private RailwayStationItem e;
    private RailwayStationItem f;
    private List g;
    private List h;
    private List i;

    static {
    }

    public RouteRailwayItem() {
    }

    protected RouteRailwayItem(Parcel parcel0) {
        super(parcel0);
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.a = parcel0.readString();
        this.b = parcel0.readString();
        this.c = parcel0.readFloat();
        this.d = parcel0.readString();
        this.e = (RailwayStationItem)parcel0.readParcelable(RailwayStationItem.class.getClassLoader());
        this.f = (RailwayStationItem)parcel0.readParcelable(RailwayStationItem.class.getClassLoader());
        this.g = parcel0.createTypedArrayList(RailwayStationItem.CREATOR);
        this.h = parcel0.createTypedArrayList(Railway.CREATOR);
        this.i = parcel0.createTypedArrayList(RailwaySpace.CREATOR);
    }

    @Override  // com.amap.api.services.route.Railway, android.os.Parcelable
    public int describeContents() {
    }

    public List getAlters() {
    }

    public RailwayStationItem getArrivalstop() {
        return this.f;
    }

    public RailwayStationItem getDeparturestop() {
        return this.e;
    }

    public float getDistance() {
    }

    public List getSpaces() {
    }

    public String getTime() {
    }

    public String getTrip() {
    }

    public String getType() {
    }

    public List getViastops() {
    }

    public void setAlters(List list0) {
    }

    public void setArrivalstop(RailwayStationItem railwayStationItem0) {
    }

    public void setDeparturestop(RailwayStationItem railwayStationItem0) {
    }

    public void setDistance(float f) {
    }

    public void setSpaces(List list0) {
    }

    public void setTime(String s) {
    }

    public void setTrip(String s) {
        this.b = s;
    }

    public void setType(String s) {
    }

    public void setViastops(List list0) {
    }

    @Override  // com.amap.api.services.route.Railway, android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.route.RouteRailwayItem.1 implements Parcelable.Creator {
        com.amap.api.services.route.RouteRailwayItem.1() {
            super();
        }

        public RouteRailwayItem a(Parcel parcel0) {
        }

        public RouteRailwayItem[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

