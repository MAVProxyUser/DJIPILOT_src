package com.google.android.material.stateful;

import android.os.Parcel;
import android.os.Parcelable.ClassLoaderCreator;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.collection.SimpleArrayMap;
import androidx.customview.view.AbsSavedState;

public class ExtendableSavedState extends AbsSavedState {
    public static final Parcelable.Creator CREATOR;
    public final SimpleArrayMap extendableStates;

    static {
    }

    private ExtendableSavedState(Parcel parcel0, ClassLoader classLoader0) {
    }

    ExtendableSavedState(Parcel parcel0, ClassLoader classLoader0, com.google.android.material.stateful.ExtendableSavedState.1 extendableSavedState$10) {
    }

    public ExtendableSavedState(Parcelable parcelable0) {
    }

    @Override
    public String toString() {
    }

    @Override  // androidx.customview.view.AbsSavedState
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.google.android.material.stateful.ExtendableSavedState.1 implements Parcelable.ClassLoaderCreator {
        public ExtendableSavedState createFromParcel(Parcel parcel0) {
        }

        public ExtendableSavedState createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$ClassLoaderCreator
        public Object createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
            return this.createFromParcel(parcel0, classLoader0);
        }

        public ExtendableSavedState[] newArray(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

