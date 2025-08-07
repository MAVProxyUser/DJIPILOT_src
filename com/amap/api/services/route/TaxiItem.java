package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

public class TaxiItem implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private LatLonPoint a;
    private LatLonPoint b;
    private float c;
    private float d;
    private String e;
    private String f;

    static {
    }

    public TaxiItem() {
    }

    protected TaxiItem(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public LatLonPoint getDestination() {
    }

    public float getDistance() {
    }

    public float getDuration() {
    }

    public LatLonPoint getOrigin() {
    }

    public String getmSname() {
    }

    public String getmTname() {
    }

    public void setDestination(LatLonPoint latLonPoint0) {
    }

    public void setDistance(float f) {
    }

    public void setDuration(float f) {
    }

    public void setOrigin(LatLonPoint latLonPoint0) {
        this.a = latLonPoint0;
    }

    public void setSname(String s) {
    }

    public void setTname(String s) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.route.TaxiItem.1 implements Parcelable.Creator {
        public TaxiItem a(Parcel parcel0) {
        }

        public TaxiItem[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.a(parcel0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.a(v);
        }
    }

}

