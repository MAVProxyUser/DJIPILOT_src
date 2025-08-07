package com.dji.analytics.f;

import android.content.Context;
import android.os.Build;
import com.dji.analytics.DJIA;
import java.util.Locale;

public class a {
    public static String a() {
        return Build.BRAND;
    }

    public static String a(Context context0) {
    }

    public static String b() {
        return Build.MODEL;
    }

    public static String b(Context context0) {
        try {
            String s = context0.getPackageManager().getPackageInfo("com.dji.industry.pilot", 0).versionName;
            if(s != null) {
                return s.length() < 0 ? "0.0.0" : s;
            }
        }
        catch(Exception unused_ex) {
            DJIA.bPD.b("DJIA", "Get app version fail.");
        }
        return "0.0.0";
    }

    public static int c() {
    }

    public static String c(Context context0) {
    }

    public static String d() {
    }

    public static String e() {
        return Locale.getDefault().getLanguage();
    }

    public static String f() {
    }

    public static String g() {
    }
}

