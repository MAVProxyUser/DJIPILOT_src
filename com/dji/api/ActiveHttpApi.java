package com.dji.api;

import com.dji.api.protocol.IActiveHttpApi;
import com.dji.util.Util;

public class ActiveHttpApi implements IActiveHttpApi {
    private static final String TAG;
    private static String bQf;
    private static String bQh;
    private static String bQi;

    static {
    }

    public static String KA() {
    }

    public static String KB() {
    }

    public static String KC() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static String KD() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static String KE() {
    }

    public static String KF() {
        return "https://active.dji.com/api/v2/user/server_location";
    }

    public static String Kr() {
        return ActiveHttpApi.Wwwwwwwwwwwwwwwwwwwwwwwww(new String[]{"api/v2/scan_code/activation"});
    }

    public static String Ks() {
        return "https://active.dji.com/api/v2/scan_code/decrypt_sn";
    }

    public static String Kt() {
    }

    public static String Ku() {
    }

    public static String Kv() {
    }

    public static String Kw() {
        return "https://active.dji.com/api/v2/activation/term";
    }

    public static String Kx() {
    }

    public static String Ky() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static String Kz() {
    }

    // String Decryptor: 3 succeeded, 0 failed
    private static String Wwwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s) {
        return Util.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("https://active.dji.com", ActiveHttpApi.bQf, arr_s);
    }

    public static void aI(String s) {
    }

    public static void aJ(String s) {
        ActiveHttpApi.bQi = s;
    }

    public static String getDomain() {
    }
}

