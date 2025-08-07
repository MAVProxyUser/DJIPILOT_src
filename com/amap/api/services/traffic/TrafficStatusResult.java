package com.amap.api.services.traffic;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.List;

public class TrafficStatusResult implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private TrafficStatusEvaluation b;
    private List c;

    static {
    }

    public TrafficStatusResult() {
    }

    protected TrafficStatusResult(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public String getDescription() {
    }

    public TrafficStatusEvaluation getEvaluation() {
        return this.b;
    }

    public List getRoads() {
    }

    public void setDescription(String s) {
        this.a = s;
    }

    public void setEvaluation(TrafficStatusEvaluation trafficStatusEvaluation0) {
    }

    public void setRoads(List list0) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.traffic.TrafficStatusResult.1 implements Parcelable.Creator {
        com.amap.api.services.traffic.TrafficStatusResult.1() {
            super();
        }

        public TrafficStatusResult a(Parcel parcel0) {
            return new TrafficStatusResult(parcel0);
        }

        public TrafficStatusResult[] a(int v) {
            return new TrafficStatusResult[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

