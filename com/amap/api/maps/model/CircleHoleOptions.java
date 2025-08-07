package com.amap.api.maps.model;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class CircleHoleOptions extends BaseHoleOptions implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private LatLng point;
    private double radius;

    static {
    }

    public CircleHoleOptions() {
    }

    protected CircleHoleOptions(Parcel parcel0) {
    }

    public CircleHoleOptions center(LatLng latLng0) {
        this.point = latLng0;
        return this;
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LatLng getCenter() {
    }

    public double getRadius() {
    }

    public CircleHoleOptions radius(double f) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        Bundle bundle0 = new Bundle();
        LatLng latLng0 = this.point;
        if(latLng0 != null) {
            bundle0.putDouble("lat", latLng0.latitude);
            bundle0.putDouble("lng", this.point.longitude);
        }
        parcel0.writeBundle(bundle0);
        parcel0.writeDouble(this.radius);
    }

    final class com.amap.api.maps.model.CircleHoleOptions.1 implements Parcelable.Creator {
        public CircleHoleOptions a(Parcel parcel0) {
        }

        public CircleHoleOptions[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

