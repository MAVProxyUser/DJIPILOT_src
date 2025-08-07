package com.amap.api.services.help;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

public class Tip implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private LatLonPoint b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;

    static {
        Tip.CREATOR = new Parcelable.Creator() {
            public Tip a(Parcel parcel0) {
            }

            public Tip[] a(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        };
    }

    public Tip() {
        this.h = "";
    }

    private Tip(Parcel parcel0) {
    }

    Tip(Parcel parcel0, com.amap.api.services.help.Tip.1 tip$10) {
        this(parcel0);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public String getAdcode() {
    }

    public String getAddress() {
    }

    public String getDistrict() {
        return this.d;
    }

    public String getName() {
        return this.c;
    }

    public String getPoiID() {
    }

    public LatLonPoint getPoint() {
    }

    public String getTypeCode() {
        return this.g;
    }

    public void setAdcode(String s) {
    }

    public void setAddress(String s) {
    }

    public void setDistrict(String s) {
    }

    public void setID(String s) {
    }

    public void setName(String s) {
    }

    public void setPostion(LatLonPoint latLonPoint0) {
    }

    public void setTypeCode(String s) {
        this.g = s;
    }

    @Override
    public String toString() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

