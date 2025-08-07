package com.yalantis.ucrop.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class AspectRatio implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final String iOd;
    private final float iOe;
    private final float iOf;

    static {
        AspectRatio.CREATOR = new Parcelable.Creator() {
            public AspectRatio[] ER(int v) {
            }

            public AspectRatio Illlllllllll(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
                return this.Illlllllllll(parcel0);
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        };
    }

    protected AspectRatio(Parcel parcel0) {
    }

    public AspectRatio(String s, float f, float f1) {
    }

    public String cLP() {
    }

    public float cLQ() {
    }

    public float cLR() {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

