package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.List;

public class WalkRouteResult extends RouteResult implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private List a;
    private WalkRouteQuery b;

    static {
    }

    public WalkRouteResult() {
    }

    public WalkRouteResult(Parcel parcel0) {
    }

    @Override  // com.amap.api.services.route.RouteResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List getPaths() {
    }

    public WalkRouteQuery getWalkQuery() {
    }

    public void setPaths(List list0) {
    }

    public void setWalkQuery(WalkRouteQuery routeSearch$WalkRouteQuery0) {
    }

    @Override  // com.amap.api.services.route.RouteResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.route.WalkRouteResult.1 implements Parcelable.Creator {
        public WalkRouteResult a(Parcel parcel0) {
        }

        public WalkRouteResult[] a(int v) {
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

