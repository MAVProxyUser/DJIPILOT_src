package com.dji.industry.pilot.data.service.config;

import dji.sdk.sdkmanager.DJISDKManager;

public class ServiceConfig {
    public static final int TIME_OUT;
    public static boolean cTu;

    static {
        try {
            System.loadLibrary("config");
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
        ServiceConfig.cTu = false;
    }

    public static void bM(boolean z) {
        ServiceConfig.cTu = z;
    }

    public static void bN(boolean z) {
    }

    public static native String getDbSecretKey() {
    }

    public static native String getReportAppId() {
    }

    public static native String getReportAppKey() {
    }

    public static native String getReportSecretKey() {
    }

    public static native String getSecretKey128() {
    }

    public static native String getSecretKey256() {
    }

    public static native String getServerConfigName() {
    }

    public static native String getServerConfigPsw() {
    }

    public static boolean isLDMEnabled() {
        return (DJISDKManager.getInstance().getLDMManager().isLDMEnabled()) || (ServiceConfig.cTu);
    }

    public static boolean isLDMSupported() {
    }
}

