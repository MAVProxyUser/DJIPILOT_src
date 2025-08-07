package com.mapbox.mapboxsdk.geometry;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class VisibleRegion implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public final LatLng iaX;
    public final LatLng iaY;
    public final LatLng iaZ;
    public final LatLng iba;
    public final LatLngBounds ibb;

    static {
    }

    private VisibleRegion(Parcel parcel0) {
        this.iaX = (LatLng)parcel0.readParcelable(LatLng.class.getClassLoader());
        this.iaY = (LatLng)parcel0.readParcelable(LatLng.class.getClassLoader());
        this.iaZ = (LatLng)parcel0.readParcelable(LatLng.class.getClassLoader());
        this.iba = (LatLng)parcel0.readParcelable(LatLng.class.getClassLoader());
        this.ibb = (LatLngBounds)parcel0.readParcelable(LatLngBounds.class.getClassLoader());
    }

    VisibleRegion(Parcel parcel0, com.mapbox.mapboxsdk.geometry.VisibleRegion.1 visibleRegion$10) {
    }

    public VisibleRegion(LatLng latLng0, LatLng latLng1, LatLng latLng2, LatLng latLng3, LatLngBounds latLngBounds0) {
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
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.mapbox.mapboxsdk.geometry.VisibleRegion.1 implements Parcelable.Creator {
        public VisibleRegion[] AT(int v) {
        }

        public VisibleRegion Illllllllllllllllllllll(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

