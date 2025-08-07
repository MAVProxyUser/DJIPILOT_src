package com.dji.industry.pilot.data.service.config;

public final class BindingConfig extends BaseConfig {
    static class SingleHolder {
        private static BindingConfig cTo;

        static {
            SingleHolder.cTo = new BindingConfig(null);
        }

        static BindingConfig ajg() {
        }
    }

    public static final String URL_PATH;

    private BindingConfig() {
    }

    BindingConfig(com.dji.industry.pilot.data.service.config.BindingConfig.1 bindingConfig$10) {
    }

    @Override  // com.dji.industry.pilot.data.service.config.BaseConfig
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ServiceTypeEnum baseConfig$ServiceTypeEnum0) {
    }

    @Override  // com.dji.industry.pilot.data.service.config.BaseConfig
    public String aiZ() {
        return this.getBindingUrl(this.ajb().get());
    }

    @Override  // com.dji.industry.pilot.data.service.config.BaseConfig
    public String aja() {
        return this.getBindingAppKey(this.ajb().get());
    }

    @Override  // com.dji.industry.pilot.data.service.config.BaseConfig
    public ServiceTypeEnum ajb() {
    }

    private native String getBindingAppKey(int arg1) {
    }

    private native String getBindingUrl(int arg1) {
    }

    public static BindingConfig getInstance() {
    }

    class com.dji.industry.pilot.data.service.config.BindingConfig.1 {
    }

}

