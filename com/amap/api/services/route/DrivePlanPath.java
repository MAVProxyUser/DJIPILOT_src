package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

public class DrivePlanPath implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    float a;
    int b;
    private List c;

    static {
        DrivePlanPath.CREATOR = new Parcelable.Creator() {
            public DrivePlanPath a(Parcel parcel0) {
            }

            public DrivePlanPath[] a(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        };
    }

    public DrivePlanPath() {
        this.c = new ArrayList();
    }

    public DrivePlanPath(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public float getDistance() {
        return this.a;
    }

    public List getSteps() {
        return this.c;
    }

    public float getTrafficLights() {
    }

    public void setDistance(float f) {
    }

    public void setSteps(List list0) {
    }

    public void setTrafficLights(int v) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

