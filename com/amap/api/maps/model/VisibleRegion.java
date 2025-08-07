package com.amap.api.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.mapcore.util.eq;

public final class VisibleRegion implements Parcelable {
    public static final VisibleRegionCreator CREATOR;
    public final LatLng farLeft;
    public final LatLng farRight;
    public final LatLngBounds latLngBounds;
    private final int mVersionCode;
    public final LatLng nearLeft;
    public final LatLng nearRight;

    static {
    }

    VisibleRegion(int v, LatLng latLng0, LatLng latLng1, LatLng latLng2, LatLng latLng3, LatLngBounds latLngBounds0) {
    }

    public VisibleRegion(LatLng latLng0, LatLng latLng1, LatLng latLng2, LatLng latLng3, LatLngBounds latLngBounds0) {
    }

    int a() {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
        return eq.a(new String[]{eq.a("nearLeft", this.nearLeft), eq.a("nearRight", this.nearRight), eq.a("farLeft", this.farLeft), eq.a("farRight", this.farRight), eq.a("latLngBounds", this.latLngBounds)});
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

