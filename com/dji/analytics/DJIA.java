package com.dji.analytics;

import android.content.Context;
import com.dji.analytics.c.a;
import com.dji.analytics.c.b;
import com.dji.analytics.d.c;
import java.util.HashMap;

public class DJIA {
    public static final String LOG_TAG;
    private static boolean a;
    private static boolean b;
    public static boolean bPC;
    public static b bPD;
    private static ReportConfig bPE;
    public static String bPF;
    private static final Object c;
    public static String mAppId;
    public static Context mContext;

    static {
        DJIA.LOG_TAG = "DJIA";
        DJIA.bPC = false;
        DJIA.a = false;
        DJIA.b = false;
        DJIA.c = new Object();
        DJIA.bPD = new a();
    }

    public static void D(boolean z) {
    }

    public static void E(boolean z) {
    }

    public static void F(boolean z) {
    }

    public static void G(boolean z) {
    }

    public static ReportConfig JA() {
    }

    public static void JB() {
    }

    public static boolean JC() {
    }

    public static boolean JD() {
    }

    public static String JE() {
    }

    public static void JF() {
    }

    public static boolean JG() {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, String s, String s1, ReportConfig reportConfig0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, HashMap hashMap0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, HashMap hashMap0, boolean z) {
        DJIA.bPD.Kkkkkkkkkkk(DJIA.LOG_TAG, "DJIA logEvent <" + s + ">");
        if(DJIA.b) {
            DJIA.bPD.Kkkkkkkkkkk(DJIA.LOG_TAG, "DJIA is in develop mode. :)");
            return false;
        }
        if(!DJIA.a && !z) {
            if(DJIA.bPC) {
                DJIA.bPD.Kkkkkkkkkkk(DJIA.LOG_TAG, "DJIA can not logEvent ");
            }
            return false;
        }
        if(DJIA.mContext == null) {
            DJIA.bPD.b(DJIA.LOG_TAG, "DJIA is not initialized, call init(..) method first.");
            return false;
        }
        com.dji.analytics.a.a a0 = new com.dji.analytics.a.a(s, hashMap0, z);
        if(DJIA.bPC) {
            DJIA.bPD.Kkkkkkkkkkk(DJIA.LOG_TAG, "DJIA logEvent <" + s + ">");
        }
        boolean z1 = c.JL().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(a0);
        if((z1) && (DJIA.bPC)) {
            com.dji.analytics.f.b.JN().a("ready to report:\n" + a0.toString() + "\n");
        }
        return z1;
    }

    public static void aG(String s) {
    }

    public static void addExtraData(String s, String s1) {
    }

    public static String getSessionId() {
    }

    public static void setDebug(boolean z) {
    }
}

