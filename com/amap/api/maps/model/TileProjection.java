package com.amap.api.maps.model;

import android.os.Parcel;
import android.os.Parcelable;

public class TileProjection implements Parcelable {
    public static final TileProjection CREATOR;
    public final int maxX;
    public final int maxY;
    public final int minX;
    public final int minY;
    public final int offsetX;
    public final int offsetY;

    static {
    }

    public TileProjection(int v, int v1, int v2, int v3, int v4, int v5) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

