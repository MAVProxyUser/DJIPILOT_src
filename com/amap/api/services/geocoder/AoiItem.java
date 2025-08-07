package com.amap.api.services.geocoder;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

public class AoiItem implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private String b;
    private String c;
    private LatLonPoint d;
    private Float e;

    static {
    }

    public AoiItem() {
    }

    public AoiItem(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public String getAdCode() {
    }

    public Float getAoiArea() {
    }

    public LatLonPoint getAoiCenterPoint() {
    }

    public String getAoiId() {
    }

    public String getAoiName() {
        return this.b;
    }

    public void setAdcode(String s) {
    }

    public void setArea(Float float0) {
        this.e = float0;
    }

    public void setId(String s) {
    }

    public void setLocation(LatLonPoint latLonPoint0) {
        this.d = latLonPoint0;
    }

    public void setName(String s) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.geocoder.AoiItem.1 implements Parcelable.Creator {
        public AoiItem a(Parcel parcel0) {
        }

        public AoiItem[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

