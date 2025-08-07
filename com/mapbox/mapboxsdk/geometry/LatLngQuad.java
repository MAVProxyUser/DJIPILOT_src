package com.mapbox.mapboxsdk.geometry;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class LatLngQuad implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final LatLng bottomLeft;
    private final LatLng bottomRight;
    private final LatLng topLeft;
    private final LatLng topRight;

    static {
        LatLngQuad.CREATOR = new Parcelable.Creator() {
            {
                super();
            }

            public LatLngQuad[] AQ(int v) {
            }

            public LatLngQuad Illlllllllllllllllllllllll(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        };
    }

    public LatLngQuad(LatLng latLng0, LatLng latLng1, LatLng latLng2, LatLng latLng3) {
    }

    static LatLngQuad Illllllllllllllllllllllllll(Parcel parcel0) {
    }

    private static LatLngQuad Illlllllllllllllllllllllllll(Parcel parcel0) {
        return new LatLngQuad(new LatLng(parcel0), new LatLng(parcel0), new LatLng(parcel0), new LatLng(parcel0));
    }

    public LatLng cqo() {
    }

    public LatLng cqp() {
    }

    public LatLng cqq() {
    }

    public LatLng cqr() {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override
    public int hashCode() {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

