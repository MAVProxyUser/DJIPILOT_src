package com.amap.api.services.a;

import android.content.Context;
import android.os.Handler;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IWeatherSearch;
import com.amap.api.services.weather.LocalWeatherForecastResult;
import com.amap.api.services.weather.LocalWeatherLiveResult;
import com.amap.api.services.weather.WeatherSearch.OnWeatherSearchListener;
import com.amap.api.services.weather.WeatherSearchQuery;

public class bd implements IWeatherSearch {
    private Context a;
    private WeatherSearchQuery b;
    private OnWeatherSearchListener c;
    private LocalWeatherLiveResult d;
    private LocalWeatherForecastResult e;
    private Handler f;

    public bd(Context context0) {
    }

    static LocalWeatherForecastResult a(bd bd0, LocalWeatherForecastResult localWeatherForecastResult0) {
    }

    private LocalWeatherLiveResult a() throws AMapException {
    }

    static LocalWeatherLiveResult a(bd bd0, LocalWeatherLiveResult localWeatherLiveResult0) {
    }

    static WeatherSearchQuery a(bd bd0) {
    }

    private LocalWeatherForecastResult b() throws AMapException {
    }

    static LocalWeatherLiveResult b(bd bd0) throws AMapException {
        return bd0.a();
    }

    static OnWeatherSearchListener c(bd bd0) {
    }

    static LocalWeatherLiveResult d(bd bd0) {
    }

    static Handler e(bd bd0) {
    }

    static LocalWeatherForecastResult f(bd bd0) throws AMapException {
    }

    static LocalWeatherForecastResult g(bd bd0) {
        return bd0.e;
    }

    @Override  // com.amap.api.services.interfaces.IWeatherSearch
    public WeatherSearchQuery getQuery() {
        return this.b;
    }

    @Override  // com.amap.api.services.interfaces.IWeatherSearch
    public void searchWeatherAsyn() {
        try {
            aj.a().a(new Runnable() {
                final bd a;

                @Override
                public void run() {
                }
            });
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    @Override  // com.amap.api.services.interfaces.IWeatherSearch
    public void setOnWeatherSearchListener(OnWeatherSearchListener weatherSearch$OnWeatherSearchListener0) {
    }

    @Override  // com.amap.api.services.interfaces.IWeatherSearch
    public void setQuery(WeatherSearchQuery weatherSearchQuery0) {
        this.b = weatherSearchQuery0;
    }
}

