package com.dji.industry.pilot.data.service.config;

public class FlightRecordConfig extends BaseConfig {
    static final class Singleton {
        private static final FlightRecordConfig cTr;

        static {
        }

        static FlightRecordConfig ajk() {
        }
    }

    public static final String URL_PATH;

    @Override  // com.dji.industry.pilot.data.service.config.BaseConfig
    public String aiZ() {
    }

    public String ajj() {
    }

    private static native String getAaskyUrl(int arg0) {
    }

    private native String getFlightRecordUrl(int arg1) {
    }

    public static FlightRecordConfig getInstance() {
        return Singleton.ajk();
    }
}

