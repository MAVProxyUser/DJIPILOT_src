package com.amap.api.maps;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.amap.api.maps.model.CameraPosition;

public class AMapOptionsCreator implements Parcelable.Creator {
    public AMapOptions createFromParcel(Parcel parcel0) {
        AMapOptions aMapOptions0 = new AMapOptions();
        aMapOptions0.mapType(parcel0.readInt());
        aMapOptions0.camera(((CameraPosition)parcel0.readParcelable(CameraPosition.class.getClassLoader())));
        boolean[] arr_z = parcel0.createBooleanArray();
        if(arr_z != null && arr_z.length >= 6) {
            aMapOptions0.rotateGesturesEnabled(arr_z[0]);
            aMapOptions0.scrollGesturesEnabled(arr_z[1]);
            aMapOptions0.tiltGesturesEnabled(arr_z[2]);
            aMapOptions0.zoomGesturesEnabled(arr_z[3]);
            aMapOptions0.zoomControlsEnabled(arr_z[4]);
            aMapOptions0.zOrderOnTop(arr_z[5]);
            aMapOptions0.compassEnabled(arr_z[6]);
            aMapOptions0.scaleControlsEnabled(arr_z[7]);
        }
        return aMapOptions0;
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
    }

    public AMapOptions[] newArray(int v) {
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

