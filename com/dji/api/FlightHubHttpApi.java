package com.dji.api;

import android.text.TextUtils;
import com.dji.api.protocol.IFlightHubHttpApi;
import com.dji.config.ApiConfig;

public class FlightHubHttpApi implements IFlightHubHttpApi {
    private static final String TAG;
    private static String bQf;
    private static String bQp;

    static {
    }

    public static void Kkkkkkkkk(String s, String s1) {
    }

    public static String Lu() {
        return !ApiConfig.Nb().isDebug() || (TextUtils.isEmpty(FlightHubHttpApi.bQp)) ? null : FlightHubHttpApi.bQp;
    }

    public static String getDomain() {
    }
}

