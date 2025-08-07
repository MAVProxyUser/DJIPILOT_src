package com.amap.api.services.busline;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import java.util.List;

public class BusStationItem implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private String b;
    private LatLonPoint c;
    private String d;
    private String e;
    private List f;

    static {
        BusStationItem.CREATOR = new Parcelable.Creator() {
            public BusStationItem a(Parcel parcel0) {
            }

            public BusStationItem[] a(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        };
    }

    public BusStationItem() {
    }

    private BusStationItem(Parcel parcel0) {
    }

    BusStationItem(Parcel parcel0, com.amap.api.services.busline.BusStationItem.1 busStationItem$10) {
    }

    private String a(List list0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getAdCode() {
    }

    public List getBusLineItems() {
    }

    public String getBusStationId() {
    }

    public String getBusStationName() {
    }

    public String getCityCode() {
    }

    public LatLonPoint getLatLonPoint() {
    }

    @Override
    public int hashCode() {
    }

    public void setAdCode(String s) {
    }

    public void setBusLineItems(List list0) {
    }

    public void setBusStationId(String s) {
    }

    public void setBusStationName(String s) {
    }

    public void setCityCode(String s) {
    }

    public void setLatLonPoint(LatLonPoint latLonPoint0) {
    }

    @Override
    public String toString() {
        return "BusStationName: " + this.b + " LatLonPoint: " + this.c.toString() + " BusLines: " + this.a(this.f) + " CityCode: " + this.d + " AdCode: " + this.e;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.b);
        parcel0.writeString(this.a);
        parcel0.writeValue(this.c);
        parcel0.writeString(this.d);
        parcel0.writeString(this.e);
        parcel0.writeList(this.f);
    }
}

