package com.mapzen.android.lost.internal;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.mapzen.android.lost.api.Geofence;

public class ParcelableGeofence implements Parcelable, Geofence {
    public static final Parcelable.Creator CREATOR;
    private long durationMillis;
    private int iqu;
    private int iqv;
    private double latitude;
    private double longitude;
    private float radius;
    private final String requestId;

    static {
        ParcelableGeofence.CREATOR = new Parcelable.Creator() {
            public ParcelableGeofence[] CA(int v) {
            }

            public ParcelableGeofence Illlllllllllll(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
                return this.Illlllllllllll(parcel0);
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
                return this.CA(v);
            }
        };
    }

    protected ParcelableGeofence(Parcel parcel0) {
    }

    public ParcelableGeofence(String s, double f, double f1, float f2, long v, int v1, int v2) {
    }

    public int cCN() {
    }

    public int cCO() {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getDuration() {
    }

    public double getLatitude() {
    }

    public double getLongitude() {
    }

    public float getRadius() {
    }

    @Override  // com.mapzen.android.lost.api.Geofence
    public String getRequestId() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.requestId);
    }
}

