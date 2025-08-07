package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

public class RideRouteResult extends RouteResult implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private List a;
    private RideRouteQuery b;

    static {
    }

    public RideRouteResult() {
        this.a = new ArrayList();
    }

    public RideRouteResult(Parcel parcel0) {
    }

    @Override  // com.amap.api.services.route.RouteResult, android.os.Parcelable
    public int describeContents() {
    }

    public List getPaths() {
    }

    public RideRouteQuery getRideQuery() {
    }

    public void setPaths(List list0) {
    }

    public void setRideQuery(RideRouteQuery routeSearch$RideRouteQuery0) {
    }

    @Override  // com.amap.api.services.route.RouteResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.route.RideRouteResult.1 implements Parcelable.Creator {
        public RideRouteResult a(Parcel parcel0) {
        }

        public RideRouteResult[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

