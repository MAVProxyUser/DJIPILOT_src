package com.amap.api.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.mapcore.util.eq;

public final class LatLngBounds implements Parcelable {
    public static final class Builder {
        private double mEast;
        private double mNorth;
        private double mSouth;
        private double mWest;

        private boolean a(double f) {
        }

        public LatLngBounds build() {
        }

        public Builder include(LatLng latLng0) {
        }
    }

    private static final String CLASSNAME;
    public static final LatLngBoundsCreator CREATOR;
    private final int mVersionCode;
    public final LatLng northeast;
    public final LatLng southwest;

    static {
        LatLngBounds.CREATOR = new LatLngBoundsCreator();
    }

    LatLngBounds(int v, LatLng latLng0, LatLng latLng1) {
    }

    public LatLngBounds(LatLng latLng0, LatLng latLng1) {
    }

    static double a(double f, double f1) {
    }

    private boolean a(double f) {
    }

    private boolean a(LatLngBounds latLngBounds0) {
    }

    int a() {
        return this.mVersionCode;
    }

    static double b(double f, double f1) {
    }

    private boolean b(double f) {
    }

    public static Builder builder() {
    }

    private static double c(double f, double f1) {
    }

    public boolean contains(LatLng latLng0) {
    }

    public boolean contains(LatLngBounds latLngBounds0) {
    }

    private static double d(double f, double f1) {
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

    public LatLngBounds including(LatLng latLng0) {
    }

    public boolean intersects(LatLngBounds latLngBounds0) {
    }

    @Override
    public String toString() {
        return eq.a(new String[]{eq.a("southwest", this.southwest), eq.a("northeast", this.northeast)});
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

