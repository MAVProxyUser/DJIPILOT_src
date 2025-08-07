package com.mapbox.mapboxsdk.annotations;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.mapbox.mapboxsdk.geometry.LatLng;
import java.util.List;

public final class PolylineOptions implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private Polyline hYO;

    static {
    }

    public PolylineOptions() {
        this.hYO = new Polyline();
    }

    private PolylineOptions(Parcel parcel0) {
    }

    PolylineOptions(Parcel parcel0, com.mapbox.mapboxsdk.annotations.PolylineOptions.1 polylineOptions$10) {
    }

    public PolylineOptions AL(int v) {
        this.hYO.setColor(v);
        return this;
    }

    public PolylineOptions Wwwwwwwwwwwwwwwwwwwwwww(LatLng latLng0) {
        this.hYO.Wwwwwwwwwwwwwwwwwwwwwwwwww(latLng0);
        return this;
    }

    public PolylineOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0) {
    }

    public PolylineOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng[] arr_latLng) {
    }

    public PolylineOptions aZ(float f) {
    }

    public PolylineOptions ba(float f) {
    }

    public Polyline cpw() {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public float getAlpha() {
    }

    public int getColor() {
    }

    public List getPoints() {
    }

    public float getWidth() {
    }

    @Override
    public int hashCode() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.mapbox.mapboxsdk.annotations.PolylineOptions.1 implements Parcelable.Creator {
        public PolylineOptions[] AM(int v) {
        }

        public PolylineOptions Kkkkkk(Parcel parcel0) {
            return new PolylineOptions(parcel0, null);
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.AM(v);
        }
    }

}

