package com.amap.api.services.traffic;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;

public class CircleTrafficQuery extends a implements Parcelable, Cloneable {
    public static final Parcelable.Creator CREATOR;
    private LatLonPoint b;
    private int c;

    static {
    }

    protected CircleTrafficQuery(Parcel parcel0) {
    }

    public CircleTrafficQuery(LatLonPoint latLonPoint0, int v, int v1) {
    }

    public CircleTrafficQuery clone() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public LatLonPoint getCenterPoint() {
    }

    @Override  // com.amap.api.services.traffic.a
    public int getLevel() {
        return super.getLevel();
    }

    public int getRadius() {
    }

    public void setCenterPoint(LatLonPoint latLonPoint0) {
    }

    @Override  // com.amap.api.services.traffic.a
    public void setLevel(int v) {
    }

    public void setRadius(int v) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeParcelable(this.b, v);
        parcel0.writeInt(this.c);
        parcel0.writeInt(this.a);
    }

    final class com.amap.api.services.traffic.CircleTrafficQuery.1 implements Parcelable.Creator {
        public CircleTrafficQuery a(Parcel parcel0) {
        }

        public CircleTrafficQuery[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

