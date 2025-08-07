package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

public class BusRouteResult extends RouteResult implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private float a;
    private List b;
    private BusRouteQuery c;

    static {
    }

    public BusRouteResult() {
        this.b = new ArrayList();
    }

    public BusRouteResult(Parcel parcel0) {
    }

    @Override  // com.amap.api.services.route.RouteResult, android.os.Parcelable
    public int describeContents() {
    }

    public BusRouteQuery getBusQuery() {
    }

    public List getPaths() {
    }

    public float getTaxiCost() {
    }

    public void setBusQuery(BusRouteQuery routeSearch$BusRouteQuery0) {
    }

    public void setPaths(List list0) {
        this.b = list0;
    }

    public void setTaxiCost(float f) {
    }

    @Override  // com.amap.api.services.route.RouteResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.route.BusRouteResult.1 implements Parcelable.Creator {
        public BusRouteResult a(Parcel parcel0) {
        }

        public BusRouteResult[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

