package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

public class DrivePlanStep implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private String b;
    private float c;
    private boolean d;
    private List e;

    static {
        DrivePlanStep.CREATOR = new Parcelable.Creator() {
            {
                super();
            }

            public DrivePlanStep a(Parcel parcel0) {
            }

            public DrivePlanStep[] a(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        };
    }

    public DrivePlanStep() {
    }

    public DrivePlanStep(Parcel parcel0) {
        this.e = new ArrayList();
        this.a = parcel0.readString();
        this.b = parcel0.readString();
        this.c = parcel0.readFloat();
        this.d = parcel0.readInt() == 1;
        this.c = parcel0.readFloat();
        this.e = parcel0.createTypedArrayList(LatLonPoint.CREATOR);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public String getAdCode() {
    }

    public float getDistance() {
    }

    public List getPolyline() {
    }

    public String getRoad() {
    }

    public boolean getToll() {
    }

    public void setAdCode(String s) {
    }

    public void setDistance(float f) {
    }

    public void setPolyline(List list0) {
    }

    public void setRoad(String s) {
    }

    public void setToll(boolean z) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

