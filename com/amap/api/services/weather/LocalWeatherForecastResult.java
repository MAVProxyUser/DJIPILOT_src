package com.amap.api.services.weather;

public class LocalWeatherForecastResult {
    private WeatherSearchQuery a;
    private LocalWeatherForecast b;

    private LocalWeatherForecastResult(WeatherSearchQuery weatherSearchQuery0, LocalWeatherForecast localWeatherForecast0) {
    }

    public static LocalWeatherForecastResult createPagedResult(WeatherSearchQuery weatherSearchQuery0, LocalWeatherForecast localWeatherForecast0) {
        return new LocalWeatherForecastResult(weatherSearchQuery0, localWeatherForecast0);
    }

    public LocalWeatherForecast getForecastResult() {
    }

    public WeatherSearchQuery getWeatherForecastQuery() {
        return this.a;
    }
}

