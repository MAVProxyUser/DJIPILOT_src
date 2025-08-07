package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

public class Doorway implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private LatLonPoint b;

    static {
        Doorway.CREATOR = new Parcelable.Creator() {
            {
                super();
            }

            public Doorway a(Parcel parcel0) {
                return new Doorway(parcel0);
            }

            public Doorway[] a(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
                return null;
            }
        };
    }

    public Doorway() {
    }

    public Doorway(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public LatLonPoint getLatLonPoint() {
        return this.b;
    }

    public String getName() {
    }

    public void setLatLonPoint(LatLonPoint latLonPoint0) {
    }

    public void setName(String s) {
        this.a = s;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

