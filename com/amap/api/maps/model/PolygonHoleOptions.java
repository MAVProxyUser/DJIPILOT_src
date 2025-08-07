package com.amap.api.maps.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.List;

public class PolygonHoleOptions extends BaseHoleOptions implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final List points;

    static {
    }

    public PolygonHoleOptions() {
    }

    protected PolygonHoleOptions(Parcel parcel0) {
        this.points = parcel0.createTypedArrayList(LatLng.CREATOR);
        this.isPolygonHoleOptions = true;
    }

    public PolygonHoleOptions addAll(Iterable iterable0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public List getPoints() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.maps.model.PolygonHoleOptions.1 implements Parcelable.Creator {
        public PolygonHoleOptions a(Parcel parcel0) {
            return new PolygonHoleOptions(parcel0);
        }

        public PolygonHoleOptions[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.a(v);
        }
    }

}

