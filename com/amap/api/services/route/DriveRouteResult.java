package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.List;

public class DriveRouteResult extends RouteResult implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private float a;
    private List b;
    private DriveRouteQuery c;

    static {
    }

    public DriveRouteResult() {
    }

    public DriveRouteResult(Parcel parcel0) {
    }

    @Override  // com.amap.api.services.route.RouteResult, android.os.Parcelable
    public int describeContents() {
    }

    public DriveRouteQuery getDriveQuery() {
        return this.c;
    }

    public List getPaths() {
        return this.b;
    }

    public float getTaxiCost() {
    }

    public void setDriveQuery(DriveRouteQuery routeSearch$DriveRouteQuery0) {
    }

    public void setPaths(List list0) {
    }

    public void setTaxiCost(float f) {
    }

    @Override  // com.amap.api.services.route.RouteResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.route.DriveRouteResult.1 implements Parcelable.Creator {
        com.amap.api.services.route.DriveRouteResult.1() {
            super();
        }

        public DriveRouteResult a(Parcel parcel0) {
        }

        public DriveRouteResult[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

