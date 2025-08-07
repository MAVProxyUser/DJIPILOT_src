package com.amap.api.services.traffic;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class TrafficStatusEvaluation implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;

    static {
        TrafficStatusEvaluation.CREATOR = new Parcelable.Creator() {
            {
                super();
            }

            public TrafficStatusEvaluation a(Parcel parcel0) {
                return new TrafficStatusEvaluation(parcel0);
            }

            public TrafficStatusEvaluation[] a(int v) {
                return new TrafficStatusEvaluation[v];
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        };
    }

    public TrafficStatusEvaluation() {
    }

    protected TrafficStatusEvaluation(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public String getBlocked() {
    }

    public String getCongested() {
    }

    public String getDescription() {
    }

    public String getExpedite() {
    }

    public String getStatus() {
    }

    public String getUnknown() {
    }

    public void setBlocked(String s) {
    }

    public void setCongested(String s) {
    }

    public void setDescription(String s) {
    }

    public void setExpedite(String s) {
        this.a = s;
    }

    public void setStatus(String s) {
    }

    public void setUnknown(String s) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.a);
        parcel0.writeString(this.b);
        parcel0.writeString(this.c);
        parcel0.writeString(this.d);
        parcel0.writeString(this.e);
        parcel0.writeString(this.f);
    }
}

