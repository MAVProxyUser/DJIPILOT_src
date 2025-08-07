package com.codekidlabs.storagechooser.utils;

import android.content.SharedPreferences;
import android.os.Build.VERSION;
import android.text.TextUtils;
import com.codekidlabs.storagechooser.models.Config;
import java.io.File;

public class DiskUtil {
    public static final String bFg;
    public static final String bFh;
    public static final String bFi;
    public static final String bFj;
    public static String bFk;
    private static final String bFl;
    private static final String bFm;
    private static final String bFn;
    private static final String bFo;

    static {
    }

    public static boolean FA() {
        return DiskUtil.FB() != null;
    }

    private static String FB() {
    }

    public static int Fs() {
        return Build.VERSION.SDK_INT;
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static boolean Ft() {
    }

    public static boolean Fu() {
    }

    public static boolean Fv() {
    }

    public static boolean Fw() {
    }

    public static String Fx() {
    }

    public static String Fy() {
        return "/mnt/external_sd";
    }

    public static String Fz() {
    }

    public static boolean W(String s) {
        if(TextUtils.isEmpty(s)) {
            return false;
        }
        try {
            return new File(s).exists();
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
            return false;
        }
    }

    private static boolean Wwwwwwwwwwww(File file0) {
        return file0 != null && !file0.isFile() && ((file0.isDirectory()) || (file0.mkdirs()));
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SharedPreferences sharedPreferences0, String s) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Config config0) {
    }
}

