package dji.ui.utils;

import android.content.Context;
import dji.common.bus.UXSDKEventBus;
import dji.midware.util.DjiSharedPreferencesManager;
import dji.ui.internal.Events.XT2PIPModeValueChangedEvent;

public class UILibSharedPreferences {
    private static final int TYPE_NONE;
    public static final int crh;
    public static final int cri;
    public static final int crj;
    public static final int crk;
    public static final int crm;
    public static final int crn;
    private static final String cuj;
    public static final int cvl;
    public static final int cvm;
    public static final int cvn;
    public static final int cvo;
    public static final int cvp;
    public static final int cvq;
    public static final int cvr;
    private static final String mTe;
    private static final String mTf;
    private static final String mTg;
    private static final String mTh;
    private static final String mTi;
    private static final String mTj;
    private static final String mTk;
    private static final String mTl;
    private static final int mTm;
    private static final String myn;

    public static void Illll(Context context0, int v) {
    }

    public static void Illlll(Context context0, int v) {
        DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, "pref_key_parallel_mode", v);
    }

    public static void Illllll(Context context0, int v) {
    }

    public static void Illlllll(Context context0, int v) {
    }

    public static void Illllllll(Context context0, int v) {
        DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, "pref_key_xt2_pip_mode_value", v);
        UXSDKEventBus.getInstance().post(new XT2PIPModeValueChangedEvent());
    }

    public static int Illlllllll(Context context0, int v) {
    }

    public static void Illllllllll(Context context0, int v) {
    }

    public static void Wwwwwwwwwwwwwwwww(Context context0, boolean z) {
    }

    public static void Wwwwwwwwwwwwwwwwww(Context context0, boolean z) {
    }

    public static void Wwwwwwwwwwwwwwwwwww(Context context0, boolean z) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, float f) {
        DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, "pref_key_temp_alert_threshold_in_celsius", f);
    }

    public static boolean dl(Context context0) {
    }

    public static float dm(Context context0) {
    }

    public static int dn(Context context0) {
        return DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, "pref_key_temperature_unit", 1);
    }

    public static int do(Context context0) {
    }

    public static int dp(Context context0) {
    }

    public static int dq(Context context0) {
    }

    public static int dr(Context context0) {
    }

    public static boolean ds(Context context0) {
    }

    public static boolean dt(Context context0) {
    }
}

