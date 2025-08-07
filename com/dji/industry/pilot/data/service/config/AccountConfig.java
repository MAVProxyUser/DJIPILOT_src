package com.dji.industry.pilot.data.service.config;

import java.util.HashMap;
import java.util.Map;

public class AccountConfig extends BaseConfig {
    static class AccountSingletonHolder {
        private static AccountConfig cTj;

        static {
        }

        static AccountConfig ajd() {
        }
    }

    public static final String URL_PATH;
    public static final int VERSION;
    public static final String cTh;
    public static final String cTi;

    private AccountConfig() {
    }

    AccountConfig(com.dji.industry.pilot.data.service.config.AccountConfig.1 accountConfig$10) {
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
    }

    @Override  // com.dji.industry.pilot.data.service.config.BaseConfig
    public Map ajc() {
        Map map0 = new HashMap(3);
        String s = this.getAccountUrl(ServiceTypeEnum.BETA.get());
        map0.put(ServiceTypeEnum.BETA, s);
        String s1 = this.getAccountUrl(ServiceTypeEnum.RELEASE.get());
        map0.put(ServiceTypeEnum.RELEASE, s1);
        return map0;
    }

    private native String getAccountAppKey(int arg1) {
    }

    private native String getAccountUrl(int arg1) {
    }

    public static AccountConfig getInstance() {
        return AccountSingletonHolder.ajd();
    }

    class com.dji.industry.pilot.data.service.config.AccountConfig.1 {
    }

}

