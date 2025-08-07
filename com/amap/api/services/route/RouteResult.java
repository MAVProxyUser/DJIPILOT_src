package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

public class RouteResult implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private LatLonPoint a;
    private LatLonPoint b;

    static {
    }

    public RouteResult() {
    }

    public RouteResult(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public LatLonPoint getStartPos() {
    }

    public LatLonPoint getTargetPos() {
    }

    public void setStartPos(LatLonPoint latLonPoint0) {
    }

    public void setTargetPos(LatLonPoint latLonPoint0) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.route.RouteResult.1 implements Parcelable.Creator {
        com.amap.api.services.route.RouteResult.1() {
            super();
        }

        public RouteResult a(Parcel parcel0) {
            return new RouteResult(parcel0);
        }

        public RouteResult[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

