package com.dji.mapkit.core.offlinemaps;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Environment;

public class OfflineUtils {
    public static final String gVT;
    public static final int gVU;
    public static final int gVV;
    public static final int gVW;
    public static final int gVX;
    public static final int gVY;
    public static final long gVZ;

    public static boolean Illllllllllllllllllllll(Context context0) {
        NetworkInfo networkInfo0 = ((ConnectivityManager)context0.getSystemService("connectivity")).getActiveNetworkInfo();
        return networkInfo0 != null && (networkInfo0.isConnected());
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, int v1) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, float f) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, float f) {
    }

    public static long bh(Context context0) {
    }

    public static long bi(Context context0) {
        return context0 == null ? -1L : Environment.getExternalStorageDirectory().getTotalSpace();
    }

    public static String bj(Context context0) {
    }

    public static String bk(Context context0) {
        return context0 == null ? "unknow size" : OfflineUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Environment.getExternalStorageDirectory().getTotalSpace(), -1);
    }

    public static boolean bl(Context context0) {
    }

    public static boolean bm(Context context0) {
    }
}

