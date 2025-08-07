package com.amap.api.maps.model;

import android.os.Parcel;
import android.os.Parcelable;

public class Poi implements Parcelable {
    public static final PoiCreator CREATOR;
    private final LatLng coordinate;
    private final String name;
    private final String poiid;

    static {
        Poi.CREATOR = new PoiCreator();
    }

    public Poi(String s, LatLng latLng0, String s1) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public LatLng getCoordinate() {
    }

    public String getName() {
    }

    public String getPoiId() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.name);
        parcel0.writeParcelable(this.coordinate, v);
        parcel0.writeString(this.poiid);
    }
}

