package com.dji.api;

import android.text.TextUtils;
import com.dji.api.protocol.ISDKHttpApi;

public class SDKHttpApi implements ISDKHttpApi {
    private static String bQs;
    private static String bQt;
    private static String bQu;
    private static String bQv;

    static {
    }

    public static void Illllllllllllllllllllllllllll(String s, String s1) {
        if(!TextUtils.isEmpty(s) && !TextUtils.isEmpty(s1)) {
            SDKHttpApi.bQs = s;
            SDKHttpApi.bQu = s1;
            return;
        }
        SDKHttpApi.bQs = "";
        SDKHttpApi.bQu = "";
    }

    public static void Kk(String s, String s1) {
    }

    public static String Ma() {
    }

    public static String Mb() {
    }

    public static String Mc() {
        return "https://dev.dji.com/sdk?";
    }
}

