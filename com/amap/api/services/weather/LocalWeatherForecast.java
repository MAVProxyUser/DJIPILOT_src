package com.amap.api.services.weather;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

public class LocalWeatherForecast implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private String b;
    private String c;
    private String d;
    private List e;

    static {
    }

    public LocalWeatherForecast() {
    }

    public LocalWeatherForecast(Parcel parcel0) {
        this.e = new ArrayList();
        this.a = parcel0.readString();
        this.b = parcel0.readString();
        this.c = parcel0.readString();
        this.d = parcel0.readString();
        this.e = parcel0.readArrayList(LocalWeatherForecast.class.getClassLoader());
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public String getAdCode() {
    }

    public String getCity() {
    }

    public String getProvince() {
    }

    public String getReportTime() {
    }

    public List getWeatherForecast() {
    }

    public void setAdCode(String s) {
        this.c = s;
    }

    public void setCity(String s) {
    }

    public void setProvince(String s) {
    }

    public void setReportTime(String s) {
    }

    public void setWeatherForecast(List list0) {
        this.e = list0;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.weather.LocalWeatherForecast.1 implements Parcelable.Creator {
        public LocalWeatherForecast a(Parcel parcel0) {
        }

        public LocalWeatherForecast[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return null;
        }
    }

}

