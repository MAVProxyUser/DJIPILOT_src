package com.dji.mapkit.lbs;

import dji.log.DJILog;

public final class DJILocationLog {
    private static final String TAG;

    public static void LOGD(String s) {
    }

    public static void LOGE(String s) {
    }

    public static void LOGI(String s) {
    }

    public static void nd(String s) {
    }

    public static void ne(String s) {
    }

    public static void nf(String s) {
        DJILog.logWriteE("DJILocationManager", s, "DJILocationManager");
    }
}

