package com.amap.api.services.busline;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.Date;
import java.util.List;

public class BusLineItem implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private float a;
    private String b;
    private String c;
    private String d;
    private List e;
    private List f;
    private String g;
    private String h;
    private String i;
    private Date j;
    private Date k;
    private String l;
    private float m;
    private float n;
    private List o;

    static {
        BusLineItem.CREATOR = new Parcelable.Creator() {
            {
                super();
            }

            public BusLineItem a(Parcel parcel0) {
            }

            public BusLineItem[] a(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        };
    }

    public BusLineItem() {
    }

    public BusLineItem(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public float getBasicPrice() {
    }

    public List getBounds() {
    }

    public String getBusCompany() {
        return this.l;
    }

    public String getBusLineId() {
    }

    public String getBusLineName() {
        return this.b;
    }

    public String getBusLineType() {
        return this.c;
    }

    public List getBusStations() {
    }

    public String getCityCode() {
        return this.d;
    }

    public List getDirectionsCoordinates() {
        return this.e;
    }

    public float getDistance() {
    }

    public Date getFirstBusTime() {
    }

    public Date getLastBusTime() {
        return this.k == null ? null : ((Date)this.k.clone());
    }

    public String getOriginatingStation() {
    }

    public String getTerminalStation() {
    }

    public float getTotalPrice() {
    }

    @Override
    public int hashCode() {
    }

    public void setBasicPrice(float f) {
    }

    public void setBounds(List list0) {
    }

    public void setBusCompany(String s) {
    }

    public void setBusLineId(String s) {
    }

    public void setBusLineName(String s) {
    }

    public void setBusLineType(String s) {
    }

    public void setBusStations(List list0) {
    }

    public void setCityCode(String s) {
    }

    public void setDirectionsCoordinates(List list0) {
        this.e = list0;
    }

    public void setDistance(float f) {
    }

    public void setFirstBusTime(Date date0) {
    }

    public void setLastBusTime(Date date0) {
    }

    public void setOriginatingStation(String s) {
        this.h = s;
    }

    public void setTerminalStation(String s) {
    }

    public void setTotalPrice(float f) {
    }

    @Override
    public String toString() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

