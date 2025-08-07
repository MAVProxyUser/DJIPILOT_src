package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

public class RoutePlanResult implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private LatLonPoint a;
    private LatLonPoint b;

    static {
    }

    public RoutePlanResult() {
    }

    public RoutePlanResult(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LatLonPoint getStartPos() {
    }

    public LatLonPoint getTargetPos() {
    }

    public void setStartPos(LatLonPoint latLonPoint0) {
        this.a = latLonPoint0;
    }

    public void setTargetPos(LatLonPoint latLonPoint0) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.route.RoutePlanResult.1 implements Parcelable.Creator {
        public RoutePlanResult a(Parcel parcel0) {
        }

        public RoutePlanResult[] a(int v) {
            return new RoutePlanResult[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

