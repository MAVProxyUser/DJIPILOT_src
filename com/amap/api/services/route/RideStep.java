package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.List;

public class RideStep implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private String b;
    private String c;
    private float d;
    private float e;
    private List f;
    private String g;
    private String h;

    static {
        RideStep.CREATOR = new Parcelable.Creator() {
            {
                super();
            }

            public RideStep a(Parcel parcel0) {
            }

            public RideStep[] a(int v) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        };
    }

    public RideStep() {
    }

    protected RideStep(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public String getAction() {
    }

    public String getAssistantAction() {
    }

    public float getDistance() {
    }

    public float getDuration() {
    }

    public String getInstruction() {
        return this.a;
    }

    public String getOrientation() {
    }

    public List getPolyline() {
    }

    public String getRoad() {
        return this.c;
    }

    public void setAction(String s) {
    }

    public void setAssistantAction(String s) {
    }

    public void setDistance(float f) {
    }

    public void setDuration(float f) {
    }

    public void setInstruction(String s) {
    }

    public void setOrientation(String s) {
        this.b = s;
    }

    public void setPolyline(List list0) {
    }

    public void setRoad(String s) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

