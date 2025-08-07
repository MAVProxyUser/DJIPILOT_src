package com.amap.api.services.weather;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class LocalWeatherLive implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;

    static {
    }

    public LocalWeatherLive() {
    }

    public LocalWeatherLive(Parcel parcel0) {
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
    }

    public String getAdCode() {
    }

    public String getCity() {
    }

    public String getHumidity() {
    }

    public String getProvince() {
    }

    public String getReportTime() {
    }

    public String getTemperature() {
    }

    public String getWeather() {
    }

    public String getWindDirection() {
    }

    public String getWindPower() {
    }

    public void setAdCode(String s) {
    }

    public void setCity(String s) {
    }

    public void setHumidity(String s) {
    }

    public void setProvince(String s) {
        this.a = s;
    }

    public void setReportTime(String s) {
        this.i = s;
    }

    public void setTemperature(String s) {
    }

    public void setWeather(String s) {
    }

    public void setWindDirection(String s) {
    }

    public void setWindPower(String s) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.weather.LocalWeatherLive.1 implements Parcelable.Creator {
        public LocalWeatherLive a(Parcel parcel0) {
        }

        public LocalWeatherLive[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

