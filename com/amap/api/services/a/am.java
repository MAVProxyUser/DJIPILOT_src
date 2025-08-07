package com.amap.api.services.a;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.weather.LocalWeatherForecast;
import com.amap.api.services.weather.WeatherSearchQuery;

public class am extends ao {
    private LocalWeatherForecast i;

    public am(Context context0, WeatherSearchQuery weatherSearchQuery0) {
    }

    @Override  // com.amap.api.services.a.a
    protected Object a(String s) throws AMapException {
        return this.e(s);
    }

    protected LocalWeatherForecast e(String s) throws AMapException {
    }

    @Override  // com.amap.api.services.a.b
    protected String g() {
    }

    @Override  // com.amap.api.services.a.ao
    public String i() {
    }
}

