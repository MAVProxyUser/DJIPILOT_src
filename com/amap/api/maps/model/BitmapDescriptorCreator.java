package com.amap.api.maps.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public class BitmapDescriptorCreator implements Parcelable.Creator {
    public BitmapDescriptor createFromParcel(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public BitmapDescriptor[] newArray(int v) {
        return new BitmapDescriptor[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

