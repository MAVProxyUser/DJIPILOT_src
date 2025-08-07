package com.amap.api.services.poisearch;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

public class SubPoiItem implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private String b;
    private String c;
    private int d;
    private LatLonPoint e;
    private String f;
    private String g;

    static {
    }

    public SubPoiItem(Parcel parcel0) {
    }

    public SubPoiItem(String s, LatLonPoint latLonPoint0, String s1, String s2) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public int getDistance() {
        return this.d;
    }

    public LatLonPoint getLatLonPoint() {
    }

    public String getPoiId() {
    }

    public String getSnippet() {
    }

    public String getSubName() {
    }

    public String getSubTypeDes() {
    }

    public String getTitle() {
    }

    public void setDistance(int v) {
    }

    public void setLatLonPoint(LatLonPoint latLonPoint0) {
    }

    public void setPoiId(String s) {
    }

    public void setSnippet(String s) {
    }

    public void setSubName(String s) {
    }

    public void setSubTypeDes(String s) {
    }

    public void setTitle(String s) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.poisearch.SubPoiItem.1 implements Parcelable.Creator {
        public SubPoiItem a(Parcel parcel0) {
            return new SubPoiItem(parcel0);
        }

        public SubPoiItem[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.a(parcel0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return null;
        }
    }

}

