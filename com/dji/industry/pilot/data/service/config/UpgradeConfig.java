package com.dji.industry.pilot.data.service.config;

import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;

public class UpgradeConfig extends BaseConfig {
    static class SingleHolder {
        private static UpgradeConfig cTv;

        static {
        }

        static UpgradeConfig ajm() {
        }
    }

    private UpgradeConfig() {
    }

    UpgradeConfig(com.dji.industry.pilot.data.service.config.UpgradeConfig.1 upgradeConfig$10) {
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
        return ServiceTypeEnum.find(SharedPreferencesUtil.getInt(this.cTl, ServiceTypeEnum.RELEASE.get(), false));
    }

    public static UpgradeConfig getInstance() {
    }

    private native String getUpgradeAppKey(int arg1) {
    }

    private native String getUpgradeUrl(int arg1) {
    }

    class com.dji.industry.pilot.data.service.config.UpgradeConfig.1 {
    }

}

