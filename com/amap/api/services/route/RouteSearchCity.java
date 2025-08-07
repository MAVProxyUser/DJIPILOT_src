package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.List;

public class RouteSearchCity extends SearchCity implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    List a;

    static {
    }

    public RouteSearchCity() {
    }

    public RouteSearchCity(Parcel parcel0) {
    }

    @Override  // com.amap.api.services.route.SearchCity, android.os.Parcelable
    public int describeContents() {
    }

    public List getDistricts() {
    }

    public void setDistricts(List list0) {
    }

    @Override  // com.amap.api.services.route.SearchCity, android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        super.writeToParcel(parcel0, v);
        parcel0.writeTypedList(this.a);
    }

    final class com.amap.api.services.route.RouteSearchCity.1 implements Parcelable.Creator {
        public RouteSearchCity a(Parcel parcel0) {
        }

        public RouteSearchCity[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

