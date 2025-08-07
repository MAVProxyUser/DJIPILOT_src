package com.dji.frame.util;

import android.content.Context;
import android.os.Build.VERSION;
import java.io.File;
import java.util.HashMap;

public class V_DiskUtil {
    private static String TAG;
    private static String bdI;
    private static String cbq;
    public static String cbr;
    public static String cbs;

    static {
    }

    public static String IIl(Context context0) {
    }

    public static HashMap PB() {
    }

    private static String PC() {
    }

    public static File Wwwwwwww(Context context0, String s) {
        return new File(V_DiskUtil.cbs + V_DiskUtil.Wwwwwwwwww(context0, s));
    }

    public static String Wwwwwwwww(Context context0, String s) {
    }

    public static String Wwwwwwwwww(Context context0, String s) {
        if(Build.VERSION.SDK_INT > 28) {
            V_DiskUtil.bdI = context0.getExternalFilesDir("DJI").getPath() + File.separator;
        }
        return V_DiskUtil.bdI + "com.dji.industry.pilot" + File.separator + s;
    }

    public static void cu(String s) {
    }

    public static File getDiskCacheDir(Context context0, String s) {
    }

    public static long getUsableSpace(File file0) {
    }
}

