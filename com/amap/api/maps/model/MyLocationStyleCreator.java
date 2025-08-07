package com.amap.api.maps.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;

public class MyLocationStyleCreator implements Parcelable.Creator {
    public MyLocationStyle createFromParcel(Parcel parcel0) {
        MyLocationStyle myLocationStyle0 = new MyLocationStyle();
        myLocationStyle0.myLocationIcon(((BitmapDescriptor)parcel0.readParcelable(BitmapDescriptor.class.getClassLoader())));
        myLocationStyle0.anchor(parcel0.readFloat(), parcel0.readFloat());
        myLocationStyle0.radiusFillColor(parcel0.readInt());
        myLocationStyle0.strokeColor(parcel0.readInt());
        myLocationStyle0.strokeWidth(parcel0.readFloat());
        myLocationStyle0.myLocationType(parcel0.readInt());
        myLocationStyle0.interval(parcel0.readLong());
        boolean[] arr_z = new boolean[7];
        parcel0.readBooleanArray(arr_z);
        myLocationStyle0.showMyLocation(arr_z[0]);
        return myLocationStyle0;
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
    }

    public MyLocationStyle[] newArray(int v) {
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

