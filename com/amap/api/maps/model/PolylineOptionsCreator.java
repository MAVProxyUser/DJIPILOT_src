package com.amap.api.maps.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import java.util.ArrayList;

public class PolylineOptionsCreator implements Parcelable.Creator {
    public PolylineOptions createFromParcel(Parcel parcel0) {
        PolylineOptions polylineOptions0 = new PolylineOptions();
        ArrayList arrayList0 = new ArrayList();
        parcel0.readTypedList(arrayList0, LatLng.CREATOR);
        float f = parcel0.readFloat();
        int v = parcel0.readInt();
        int v1 = parcel0.readInt();
        float f1 = parcel0.readFloat();
        float f2 = parcel0.readFloat();
        polylineOptions0.a = parcel0.readString();
        polylineOptions0.lineCapType(LineCapType.valueOf(parcel0.readInt()));
        polylineOptions0.lineJoinType(LineJoinType.valueOf(parcel0.readInt()));
        boolean[] arr_z = new boolean[5];
        parcel0.readBooleanArray(arr_z);
        polylineOptions0.addAll(arrayList0);
        polylineOptions0.width(f);
        polylineOptions0.color(v);
        polylineOptions0.setDottedLineType(v1);
        polylineOptions0.zIndex(f1);
        polylineOptions0.transparency(f2);
        polylineOptions0.visible(arr_z[0]);
        polylineOptions0.setDottedLine(arr_z[1]);
        polylineOptions0.geodesic(arr_z[2]);
        polylineOptions0.useGradient(arr_z[3]);
        polylineOptions0.aboveMaskLayer(arr_z[4]);
        polylineOptions0.setCustomTexture(((BitmapDescriptor)parcel0.readParcelable(BitmapDescriptor.class.getClassLoader())));
        polylineOptions0.setCustomTextureList(parcel0.readArrayList(BitmapDescriptor.class.getClassLoader()));
        polylineOptions0.setCustomTextureIndex(parcel0.readArrayList(Integer.class.getClassLoader()));
        polylineOptions0.colorValues(parcel0.readArrayList(Integer.class.getClassLoader()));
        polylineOptions0.setShownRatio(parcel0.readFloat());
        return polylineOptions0;
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public PolylineOptions[] newArray(int v) {
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
    }
}

