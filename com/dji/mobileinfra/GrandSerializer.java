package com.dji.mobileinfra;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Date;
import java.util.Map;

public class GrandSerializer {
    private Context context;
    private static volatile String deviceId;
    private static final String hgk;
    private SharedPreferenceCache hgl;
    private Clock hgm;
    private static volatile GrandSerializer hgn;

    static {
    }

    public GrandSerializer() {
    }

    GrandSerializer(Context context0) {
    }

    public Map Kkkkkkkkkkkkkkkkkkkkkkk(String s, String s1, String s2) {
    }

    public Map Kkkkkkkkkkkkkkkkkkkkkkkk(String s, String s1, String s2) {
    }

    public Map Wwwwwwwwwwww(String s, String s1, String s2, String s3) {
    }

    public Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3, String s4) {
    }

    public String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, SharedPreferences sharedPreferences0) {
    }

    @Deprecated
    public Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, Date date0, String s3, String s4) {
        if(date0 == null) {
            date0 = new Date();
        }
        return this.nativeGetAccountCenterHeaders(s, s1, s2, String.valueOf(date0.getTime()), s3, s4);
    }

    public Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Date date0, String s1, String s2, String s3) {
    }

    public String getDeviceId() {
    }

    public static GrandSerializer getInstance() {
    }

    public static void initialize(Context context0) {
    }

    private native Map nativeGetAccountCenterHeaders(String arg1, String arg2, String arg3, String arg4, String arg5, String arg6) {
    }

    private native Map nativeGetWukongHeaders(String arg1, String arg2, String arg3, String arg4, String arg5) {
    }
}

