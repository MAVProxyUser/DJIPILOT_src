package com.mapbox.mapboxsdk.annotations;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.mapbox.mapboxsdk.geometry.LatLng;
import java.util.List;

public final class PolygonOptions implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private Polygon hYN;

    static {
        PolygonOptions.CREATOR = new Parcelable.Creator() {
            {
                super();
            }

            public PolygonOptions[] AK(int v) {
            }

            public PolygonOptions Kkkkkkk(Parcel parcel0) {
                return new PolygonOptions(parcel0, null);
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        };
    }

    public PolygonOptions() {
    }

    private PolygonOptions(Parcel parcel0) {
    }

    PolygonOptions(Parcel parcel0, com.mapbox.mapboxsdk.annotations.PolygonOptions.1 polygonOptions$10) {
    }

    public PolygonOptions AI(int v) {
    }

    public PolygonOptions AJ(int v) {
    }

    public PolygonOptions Wwwwwwwwwwwwwwwwwwwwwwww(LatLng latLng0) {
    }

    public PolygonOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0) {
        for(Object object0: iterable0) {
            this.dI(((List)object0));
        }
        return this;
    }

    public PolygonOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0) {
    }

    public PolygonOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng[] arr_latLng) {
    }

    public PolygonOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List[] arr_list) {
        for(int v = 0; v < arr_list.length; ++v) {
            this.dI(arr_list[v]);
        }
        return this;
    }

    public PolygonOptions aY(float f) {
    }

    public Polygon cpv() {
    }

    public PolygonOptions dI(List list0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public float getAlpha() {
    }

    public int getFillColor() {
    }

    public List getHoles() {
        return this.hYN.getHoles();
    }

    public List getPoints() {
        return this.hYN.getPoints();
    }

    public int getStrokeColor() {
    }

    @Override
    public int hashCode() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

