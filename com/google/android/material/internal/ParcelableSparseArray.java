package com.google.android.material.internal;

import android.os.Parcel;
import android.os.Parcelable.ClassLoaderCreator;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.SparseArray;

public class ParcelableSparseArray extends SparseArray implements Parcelable {
    public static final Parcelable.Creator CREATOR;

    static {
    }

    public ParcelableSparseArray() {
    }

    public ParcelableSparseArray(Parcel parcel0, ClassLoader classLoader0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.google.android.material.internal.ParcelableSparseArray.1 implements Parcelable.ClassLoaderCreator {
        public ParcelableSparseArray createFromParcel(Parcel parcel0) {
        }

        public ParcelableSparseArray createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
            return new ParcelableSparseArray(parcel0, classLoader0);
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$ClassLoaderCreator
        public Object createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
        }

        public ParcelableSparseArray[] newArray(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

