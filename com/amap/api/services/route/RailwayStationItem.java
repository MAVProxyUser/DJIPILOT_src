package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

public class RailwayStationItem implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private String b;
    private LatLonPoint c;
    private String d;
    private String e;
    private boolean f;
    private boolean g;
    private float h;

    static {
    }

    public RailwayStationItem() {
    }

    protected RailwayStationItem(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public String getAdcode() {
    }

    public String getID() {
    }

    public LatLonPoint getLocation() {
    }

    public String getName() {
        return this.b;
    }

    public String getTime() {
    }

    public float getWait() {
    }

    public boolean isEnd() {
    }

    public boolean isStart() {
    }

    public void setAdcode(String s) {
    }

    public void setID(String s) {
    }

    public void setLocation(LatLonPoint latLonPoint0) {
    }

    public void setName(String s) {
        this.b = s;
    }

    public void setTime(String s) {
    }

    public void setWait(float f) {
    }

    public void setisEnd(boolean z) {
    }

    public void setisStart(boolean z) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.route.RailwayStationItem.1 implements Parcelable.Creator {
        com.amap.api.services.route.RailwayStationItem.1() {
            super();
        }

        public RailwayStationItem a(Parcel parcel0) {
        }

        public RailwayStationItem[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.a(parcel0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

