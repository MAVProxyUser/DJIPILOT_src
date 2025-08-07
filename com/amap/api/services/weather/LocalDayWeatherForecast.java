package com.amap.api.services.weather;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;

public class LocalDayWeatherForecast implements Parcelable {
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
    private String j;

    static {
    }

    public LocalDayWeatherForecast() {
    }

    public LocalDayWeatherForecast(Parcel parcel0) {
        this.a = parcel0.readString();
        this.b = parcel0.readString();
        this.c = parcel0.readString();
        this.d = parcel0.readString();
        this.e = parcel0.readString();
        this.f = parcel0.readString();
        this.g = parcel0.readString();
        this.h = parcel0.readString();
        this.i = parcel0.readString();
        this.j = parcel0.readString();
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getDate() {
    }

    public String getDayTemp() {
    }

    public String getDayWeather() {
    }

    public String getDayWindDirection() {
    }

    public String getDayWindPower() {
    }

    public String getNightTemp() {
    }

    public String getNightWeather() {
        return this.d;
    }

    public String getNightWindDirection() {
    }

    public String getNightWindPower() {
    }

    public String getWeek() {
    }

    public void setDate(String s) {
        this.a = s;
    }

    public void setDayTemp(String s) {
    }

    public void setDayWeather(String s) {
        this.c = s;
    }

    public void setDayWindDirection(String s) {
        this.g = s;
    }

    public void setDayWindPower(String s) {
        this.i = s;
    }

    public void setNightTemp(String s) {
        this.f = s;
    }

    public void setNightWeather(String s) {
    }

    public void setNightWindDirection(String s) {
        this.h = s;
    }

    public void setNightWindPower(String s) {
        this.j = s;
    }

    public void setWeek(String s) {
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
    }

    final class com.amap.api.services.weather.LocalDayWeatherForecast.1 implements Parcelable.Creator {
        public LocalDayWeatherForecast a(Parcel parcel0) {
            return new LocalDayWeatherForecast(parcel0);
        }

        public LocalDayWeatherForecast[] a(int v) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
        }
    }

}

