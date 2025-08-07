package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

public class RouteBusWalkItem extends WalkPath implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private LatLonPoint a;
    private LatLonPoint b;

    static {
        RouteBusWalkItem.CREATOR = new Parcelable.Creator() {
            public RouteBusWalkItem a(Parcel parcel0) {
            }

            public RouteBusWalkItem[] a(int v) {
                return null;
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
                return this.a(parcel0);
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
                return null;
            }
        };
    }

    public RouteBusWalkItem() {
    }

    public RouteBusWalkItem(Parcel parcel0) {
    }

    @Override  // com.amap.api.services.route.WalkPath, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LatLonPoint getDestination() {
    }

    public LatLonPoint getOrigin() {
    }

    public void setDestination(LatLonPoint latLonPoint0) {
    }

    public void setOrigin(LatLonPoint latLonPoint0) {
    }

    @Override  // com.amap.api.services.route.WalkPath, android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }
}

