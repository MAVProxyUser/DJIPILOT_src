package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

public class WalkStep implements Parcelable {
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
    }

    public WalkStep() {
    }

    public WalkStep(Parcel parcel0) {
        this.f = new ArrayList();
        this.a = parcel0.readString();
        this.b = parcel0.readString();
        this.c = parcel0.readString();
        this.d = parcel0.readFloat();
        this.e = parcel0.readFloat();
        this.f = parcel0.createTypedArrayList(LatLonPoint.CREATOR);
        this.g = parcel0.readString();
        this.h = parcel0.readString();
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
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
    }

    public String getOrientation() {
    }

    public List getPolyline() {
    }

    public String getRoad() {
    }

    public void setAction(String s) {
    }

    public void setAssistantAction(String s) {
    }

    public void setDistance(float f) {
    }

    public void setDuration(float f) {
        this.e = f;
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

    final class com.amap.api.services.route.WalkStep.1 implements Parcelable.Creator {
        com.amap.api.services.route.WalkStep.1() {
            super();
        }

        public WalkStep a(Parcel parcel0) {
            return new WalkStep(parcel0);
        }

        public WalkStep[] a(int v) {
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

