package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.List;

public class TMC implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private int a;
    private String b;
    private List c;

    static {
        TMC.CREATOR = new Parcelable.Creator() {
            public TMC a(Parcel parcel0) {
            }

            public TMC[] a(int v) {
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

    public TMC() {
    }

    public TMC(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public int getDistance() {
        return this.a;
    }

    public List getPolyline() {
    }

    public String getStatus() {
    }

    public void setDistance(int v) {
    }

    public void setPolyline(List list0) {
    }

    public void setStatus(String s) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

