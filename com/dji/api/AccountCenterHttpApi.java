package com.dji.api;

import android.text.TextUtils;
import com.dji.api.protocol.IAccountCenterHttpApi;
import com.dji.config.ApiConfig;
import com.dji.util.Util;

public class AccountCenterHttpApi implements IAccountCenterHttpApi {
    private static final String TAG;
    private static String bQf;
    private static String bQg;

    static {
    }

    public static String JS() {
    }

    public static String JT() {
    }

    public static String JU() {
    }

    public static String JV() {
        return AccountCenterHttpApi.Wwwwwwwwwwwwwwwwwwwwwwwww(new String[]{"apis/apprest/v1/email_login"});
    }

    public static String JW() {
    }

    public static String JX() {
        return AccountCenterHttpApi.Wwwwwwwwwwwwwwwwwwwwwwwww(new String[]{"apis/apprest/v1/vcode"});
    }

    public static String JY() {
    }

    public static String JZ() {
    }

    public static String Ka() {
        return AccountCenterHttpApi.Wwwwwwwwwwwwwwwwwwwwwwwww(new String[]{"apis/apprest/v1/check_weak_password"});
    }

    public static String Kb() {
    }

    public static String Kc() {
    }

    public static String Kd() {
        return AccountCenterHttpApi.Wwwwwwwwwwwwwwwwwwwwwwwww(new String[]{"apis/apprest/v1/user_login"});
    }

    public static String Ke() {
    }

    public static String Kf() {
    }

    public static String Kg() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static String Kh() {
        return !ApiConfig.Nb().isDebug() || (TextUtils.isEmpty(AccountCenterHttpApi.bQg)) ? "677f5381-234d-4591-80db-33cf3203cc06" : AccountCenterHttpApi.bQg;
    }

    public static String Ki() {
        return "1wdv$ESZ@QAX3rfc";
    }

    public static String Kj() {
    }

    public static void Kkkkkkkkk(String s, String s1) {
    }

    public static String Kl() {
        return Util.Zzzzzzzzzzz("https://account.dji.com", AccountCenterHttpApi.bQf);
    }

    public static String Km() {
    }

    public static String Kn() {
    }

    public static String Ko() {
        return AccountCenterHttpApi.Wwwwwwwwwwwwwwwwwwwwwwww(new String[]{"login?showHeader=false&showThirdPart=false&appId=mobile_sdk"});
    }

    public static String Kp() {
    }

    public static String Kq() {
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s) {
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s) {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static String getDomain() {
        return "https://account-api.dji.com";
    }
}

