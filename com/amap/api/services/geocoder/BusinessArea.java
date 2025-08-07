package com.amap.api.services.geocoder;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

public class BusinessArea implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private LatLonPoint a;
    private String b;

    static {
    }

    public BusinessArea() {
    }

    public BusinessArea(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public LatLonPoint getCenterPoint() {
    }

    public String getName() {
    }

    public void setCenterPoint(LatLonPoint latLonPoint0) {
        this.a = latLonPoint0;
    }

    public void setName(String s) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeParcelable(this.a, v);
        parcel0.writeString(this.b);
    }

    final class com.amap.api.services.geocoder.BusinessArea.1 implements Parcelable.Creator {
        public BusinessArea a(Parcel parcel0) {
        }

        public BusinessArea[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

