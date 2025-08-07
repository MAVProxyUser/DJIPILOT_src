package com.amap.api.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.autonavi.ae.gmap.maploader.Pools.SynchronizedPool;

public final class Tile implements Parcelable {
    public static final b CREATOR;
    private static final SynchronizedPool M_POOL;
    public final byte[] data;
    public final int height;
    private final int mVersionCode;
    public final int width;

    static {
    }

    Tile(int v, int v1, int v2, byte[] arr_b) {
    }

    public Tile(int v, int v1, byte[] arr_b) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public static Tile obtain(int v, int v1, byte[] arr_b) {
    }

    public void recycle() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

