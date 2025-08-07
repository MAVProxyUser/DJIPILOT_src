package com.dji.api;

import android.text.TextUtils;
import com.dji.api.protocol.IUpgradeHttpApi;
import com.dji.config.ApiConfig;

public class UpgradeHttpApi implements IUpgradeHttpApi {
    private static final String TAG;
    private static String bQf;

    static {
    }

    public static boolean MK() {
        return !TextUtils.isEmpty(UpgradeHttpApi.bQf) && (ApiConfig.Nb().Nd());
    }

    public static String ML() {
        return "https://mydjiflight.dji.com/getdayv3";
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String[] arr_s) {
    }

    // String Decryptor: 4 succeeded, 0 failed
    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, Object[] arr_object) {
    }

    public static void aI(String s) {
    }

    public static String bt(String s) {
        if((ApiConfig.Nb().Nd()) && !true) {
            return "/redirect/links/GO_Test";
        }
        return TextUtils.isEmpty(s) ? "https://mydjiflight.dji.com/links/links/pilot_v2" : UpgradeHttpApi.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("https://mydjiflight.dji.com", "links/links/pilot_v2?os=android&build=%1$s", new Object[]{s});
    }

    public static String bu(String s) {
    }

    public static boolean isDebug() {
        return false;
    }

    public static boolean isOfficial() {
    }
}

