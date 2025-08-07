package com.dji.industry.pilot.data.service.config;

import java.util.Map;

public final class FlightHubConfig extends BaseConfig {
    static class SingleHolder {
        private static FlightHubConfig cTq;

        static {
        }

        static FlightHubConfig aji() {
        }
    }

    public static final String APP_ID;
    public static final String URL_PATH;
    public static final String cTp;

    private FlightHubConfig() {
    }

    FlightHubConfig(com.dji.industry.pilot.data.service.config.FlightHubConfig.1 flightHubConfig$10) {
    }

    @Override  // com.dji.industry.pilot.data.service.config.BaseConfig
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ServiceTypeEnum baseConfig$ServiceTypeEnum0) {
    }

    @Override  // com.dji.industry.pilot.data.service.config.BaseConfig
    public String aiZ() {
    }

    @Override  // com.dji.industry.pilot.data.service.config.BaseConfig
    public String aja() {
    }

    @Override  // com.dji.industry.pilot.data.service.config.BaseConfig
    public ServiceTypeEnum ajb() {
        return super.ajb();
    }

    @Override  // com.dji.industry.pilot.data.service.config.BaseConfig
    public Map ajc() {
    }

    @Override  // com.dji.industry.pilot.data.service.config.BaseConfig
    public String aje() {
    }

    @Override  // com.dji.industry.pilot.data.service.config.BaseConfig
    public String ajf() {
    }

    public String ajh() {
    }

    private native String getFlightHubEncryptKey(int arg1) {
    }

    private native String getFlightHubKeyFlag(int arg1) {
    }

    private native String getFlightHubUrl(int arg1) {
    }

    private native String getFlyRecordAppKey(int arg1) {
    }

    private native String getFlyRecordKeyFlag(int arg1) {
    }

    public static FlightHubConfig getInstance() {
    }

    class com.dji.industry.pilot.data.service.config.FlightHubConfig.1 {
    }

}

