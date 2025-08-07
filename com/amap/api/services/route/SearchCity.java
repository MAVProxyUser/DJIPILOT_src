package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class SearchCity implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private String b;
    private String c;

    static {
    }

    public SearchCity() {
    }

    public SearchCity(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getSearchCityAdCode() {
    }

    public String getSearchCityName() {
    }

    public String getSearchCitycode() {
        return this.b;
    }

    public void setSearchCityName(String s) {
    }

    public void setSearchCitycode(String s) {
    }

    public void setSearchCityhAdCode(String s) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.route.SearchCity.1 implements Parcelable.Creator {
        public SearchCity a(Parcel parcel0) {
        }

        public SearchCity[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

