package com.amap.api.services.weather;

public class WeatherSearchQuery implements Cloneable {
    public static final int WEATHER_TYPE_FORECAST;
    public static final int WEATHER_TYPE_LIVE;
    private String a;
    private int b;

    public WeatherSearchQuery() {
    }

    public WeatherSearchQuery(String s, int v) {
    }

    public WeatherSearchQuery clone() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    public String getCity() {
        return this.a;
    }

    public int getType() {
    }
}

