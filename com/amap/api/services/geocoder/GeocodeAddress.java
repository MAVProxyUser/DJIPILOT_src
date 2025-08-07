package com.amap.api.services.geocoder;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

public final class GeocodeAddress implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private LatLonPoint i;
    private String j;

    static {
        GeocodeAddress.CREATOR = new Parcelable.Creator() {
            {
                super();
            }

            public GeocodeAddress a(Parcel parcel0) {
            }

            public GeocodeAddress[] a(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        };
    }

    public GeocodeAddress() {
    }

    private GeocodeAddress(Parcel parcel0) {
    }

    GeocodeAddress(Parcel parcel0, com.amap.api.services.geocoder.GeocodeAddress.1 geocodeAddress$10) {
        this(parcel0);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public String getAdcode() {
    }

    public String getBuilding() {
    }

    public String getCity() {
    }

    public String getDistrict() {
    }

    public String getFormatAddress() {
    }

    public LatLonPoint getLatLonPoint() {
        return this.i;
    }

    public String getLevel() {
        return this.j;
    }

    public String getNeighborhood() {
    }

    public String getProvince() {
        return this.b;
    }

    public String getTownship() {
    }

    public void setAdcode(String s) {
        this.h = s;
    }

    public void setBuilding(String s) {
    }

    public void setCity(String s) {
        this.c = s;
    }

    public void setDistrict(String s) {
    }

    public void setFormatAddress(String s) {
    }

    public void setLatLonPoint(LatLonPoint latLonPoint0) {
    }

    public void setLevel(String s) {
    }

    public void setNeighborhood(String s) {
    }

    public void setProvince(String s) {
    }

    public void setTownship(String s) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.a);
        parcel0.writeString(this.b);
        parcel0.writeString(this.c);
        parcel0.writeString(this.d);
        parcel0.writeString(this.e);
        parcel0.writeString(this.f);
        parcel0.writeString(this.g);
        parcel0.writeString(this.h);
        parcel0.writeValue(this.i);
        parcel0.writeString(this.j);
    }
}

