package com.amap.api.services.weather;

import android.content.Context;
import com.amap.api.services.interfaces.IWeatherSearch;

public class WeatherSearch {
    public interface OnWeatherSearchListener {
        void onWeatherForecastSearched(LocalWeatherForecastResult arg1, int arg2);

        void onWeatherLiveSearched(LocalWeatherLiveResult arg1, int arg2);
    }

    private IWeatherSearch a;

    public WeatherSearch(Context context0) {
    }

    public WeatherSearchQuery getQuery() {
    }

    public void searchWeatherAsyn() {
    }

    public void setOnWeatherSearchListener(OnWeatherSearchListener weatherSearch$OnWeatherSearchListener0) {
    }

    public void setQuery(WeatherSearchQuery weatherSearchQuery0) {
    }
}

