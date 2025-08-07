package com.amap.api.maps.model;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;

public final class BitmapDescriptor implements Parcelable, Cloneable {
    public static final BitmapDescriptorCreator CREATOR;
    int a;
    int b;
    Bitmap c;
    private String mId;

    static {
    }

    private BitmapDescriptor(Bitmap bitmap0, int v, int v1, String s) {
    }

    BitmapDescriptor(Bitmap bitmap0, String s) {
    }

    public BitmapDescriptor clone() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Bitmap getBitmap() {
    }

    public int getHeight() {
    }

    public String getId() {
    }

    public int getWidth() {
    }

    @Override
    public int hashCode() {
    }

    public void recycle() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

