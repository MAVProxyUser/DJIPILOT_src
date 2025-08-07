package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.List;

public class DistanceResult implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private DistanceQuery a;
    private List b;

    static {
    }

    public DistanceResult() {
    }

    protected DistanceResult(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public DistanceQuery getDistanceQuery() {
    }

    public List getDistanceResults() {
    }

    public void setDistanceQuery(DistanceQuery distanceSearch$DistanceQuery0) {
    }

    public void setDistanceResults(List list0) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.route.DistanceResult.1 implements Parcelable.Creator {
        public DistanceResult a(Parcel parcel0) {
        }

        public DistanceResult[] a(int v) {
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

