package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

public class BusStep implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private RouteBusWalkItem a;
    private List b;
    private Doorway c;
    private Doorway d;
    private RouteRailwayItem e;
    private TaxiItem f;

    static {
    }

    public BusStep() {
        this.b = new ArrayList();
    }

    public BusStep(Parcel parcel0) {
        this.b = new ArrayList();
        this.a = (RouteBusWalkItem)parcel0.readParcelable(RouteBusWalkItem.class.getClassLoader());
        this.b = parcel0.createTypedArrayList(RouteBusLineItem.CREATOR);
        this.c = (Doorway)parcel0.readParcelable(Doorway.class.getClassLoader());
        this.d = (Doorway)parcel0.readParcelable(Doorway.class.getClassLoader());
        this.e = (RouteRailwayItem)parcel0.readParcelable(RouteRailwayItem.class.getClassLoader());
        this.f = (TaxiItem)parcel0.readParcelable(TaxiItem.class.getClassLoader());
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public RouteBusLineItem getBusLine() {
    }

    public List getBusLines() {
    }

    public Doorway getEntrance() {
    }

    public Doorway getExit() {
        return this.d;
    }

    public RouteRailwayItem getRailway() {
    }

    public TaxiItem getTaxi() {
    }

    public RouteBusWalkItem getWalk() {
    }

    public void setBusLine(RouteBusLineItem routeBusLineItem0) {
    }

    public void setBusLines(List list0) {
    }

    public void setEntrance(Doorway doorway0) {
        this.c = doorway0;
    }

    public void setExit(Doorway doorway0) {
    }

    public void setRailway(RouteRailwayItem routeRailwayItem0) {
    }

    public void setTaxi(TaxiItem taxiItem0) {
        this.f = taxiItem0;
    }

    public void setWalk(RouteBusWalkItem routeBusWalkItem0) {
        this.a = routeBusWalkItem0;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.route.BusStep.1 implements Parcelable.Creator {
        com.amap.api.services.route.BusStep.1() {
            super();
        }

        public BusStep a(Parcel parcel0) {
        }

        public BusStep[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

