package com.amap.api.services.routepoisearch;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

public class RoutePOIItem implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private String b;
    private LatLonPoint c;
    private float d;
    private float e;

    static {
    }

    public RoutePOIItem() {
    }

    protected RoutePOIItem(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float getDistance() {
    }

    public float getDuration() {
        return this.e;
    }

    public String getID() {
        return this.a;
    }

    public LatLonPoint getPoint() {
    }

    public String getTitle() {
        return this.b;
    }

    public void setDistance(float f) {
        this.d = f;
    }

    public void setDuration(float f) {
    }

    public void setID(String s) {
    }

    public void setPoint(LatLonPoint latLonPoint0) {
    }

    public void setTitle(String s) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.routepoisearch.RoutePOIItem.1 implements Parcelable.Creator {
        public RoutePOIItem a(Parcel parcel0) {
        }

        public RoutePOIItem[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

