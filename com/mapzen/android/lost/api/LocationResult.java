package com.mapzen.android.lost.api;

import android.content.Intent;
import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.List;

public final class LocationResult implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final List ifT;
    public static final String iqN;

    static {
        LocationResult.CREATOR = new Parcelable.Creator() {
            public LocationResult[] Cv(int v) {
            }

            public LocationResult Illlllllllllllll(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        };
    }

    protected LocationResult(Parcel parcel0) {
    }

    LocationResult(List list0) {
        this.ifT = list0;
    }

    public static LocationResult Wwwwww(Intent intent0) {
    }

    public static LocationResult dZ(List list0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Location getLastLocation() {
    }

    public List getLocations() {
    }

    public static boolean hasResult(Intent intent0) {
    }

    @Override
    public int hashCode() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeTypedList(this.ifT);
    }
}

