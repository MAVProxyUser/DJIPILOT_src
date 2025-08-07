package com.amap.api.services.core;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class LatLonSharePoint extends LatLonPoint implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;

    static {
        LatLonSharePoint.CREATOR = new Parcelable.Creator() {
            {
                super();
            }

            public LatLonSharePoint a(Parcel parcel0) {
            }

            public LatLonSharePoint[] a(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        };
    }

    public LatLonSharePoint(double f, double f1, String s) {
    }

    protected LatLonSharePoint(Parcel parcel0) {
    }

    @Override  // com.amap.api.services.core.LatLonPoint, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override  // com.amap.api.services.core.LatLonPoint
    public boolean equals(Object object0) {
    }

    public String getSharePointName() {
        return this.a;
    }

    @Override  // com.amap.api.services.core.LatLonPoint
    public int hashCode() {
    }

    public void setSharePointName(String s) {
    }

    @Override  // com.amap.api.services.core.LatLonPoint
    public String toString() {
    }

    @Override  // com.amap.api.services.core.LatLonPoint, android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

