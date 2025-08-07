package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.amap.api.services.busline.BusLineItem;
import com.amap.api.services.busline.BusStationItem;
import java.util.ArrayList;
import java.util.List;

public class RouteBusLineItem extends BusLineItem implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private BusStationItem a;
    private BusStationItem b;
    private List c;
    private int d;
    private List e;
    private float f;

    static {
    }

    public RouteBusLineItem() {
        this.c = new ArrayList();
        this.e = new ArrayList();
    }

    public RouteBusLineItem(Parcel parcel0) {
    }

    @Override  // com.amap.api.services.busline.BusLineItem, android.os.Parcelable
    public int describeContents() {
    }

    @Override  // com.amap.api.services.busline.BusLineItem
    public boolean equals(Object object0) {
    }

    public BusStationItem getArrivalBusStation() {
    }

    public BusStationItem getDepartureBusStation() {
    }

    public float getDuration() {
    }

    public int getPassStationNum() {
    }

    public List getPassStations() {
    }

    public List getPolyline() {
    }

    @Override  // com.amap.api.services.busline.BusLineItem
    public int hashCode() {
    }

    public void setArrivalBusStation(BusStationItem busStationItem0) {
    }

    public void setDepartureBusStation(BusStationItem busStationItem0) {
    }

    public void setDuration(float f) {
    }

    public void setPassStationNum(int v) {
    }

    public void setPassStations(List list0) {
    }

    public void setPolyline(List list0) {
    }

    @Override  // com.amap.api.services.busline.BusLineItem, android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        super.writeToParcel(parcel0, v);
        parcel0.writeParcelable(this.a, v);
        parcel0.writeParcelable(this.b, v);
        parcel0.writeTypedList(this.c);
        parcel0.writeInt(this.d);
        parcel0.writeTypedList(this.e);
        parcel0.writeFloat(this.f);
    }

    final class com.amap.api.services.route.RouteBusLineItem.1 implements Parcelable.Creator {
        public RouteBusLineItem a(Parcel parcel0) {
        }

        public RouteBusLineItem[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return null;
        }
    }

}

