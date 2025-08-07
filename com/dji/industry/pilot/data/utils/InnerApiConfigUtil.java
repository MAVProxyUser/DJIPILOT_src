package com.dji.industry.pilot.data.utils;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

public class InnerApiConfigUtil {
    private static final String AASKY;
    private static final String ACCOUNT_CENTER;
    private static final String ACTIVE;
    private static final String BETA_URL;
    private static final String DEBUG_KEY;
    private static final String DEBUG_URL;
    private static final String DELETE_ROUTE_URL;
    private static final String DJISERVICE;
    private static final String DJISERVICE_PUSH;
    private static final String FLIGHT;
    private static final String FLIGHTHUB;
    private static final String FLY_FORBID;
    private static final String IS_BETA;
    private static final String IS_DEBUG;
    private static final String LOG_SERVICE;
    private static final String RTK_SERVICE;
    private static final String SDK;
    private static final String SKYPIXEL;
    private static final String STRING_IS_DEBUG_OPEN;
    private static final String TAG;
    private static final String UPGRADE;
    private static boolean cUD;

    static {
        InnerApiConfigUtil.TAG = "com.dji.industry.pilot.data.utils.InnerApiConfigUtil";
        InnerApiConfigUtil.cUD = false;
    }

    public static File Sssss(Context context0) {
    }

    private static void Ssssss(Context context0) {
    }

    private static String Sssssss(Context context0) {
        StringBuilder stringBuilder0;
        File file0 = InnerApiConfigUtil.Sssss(context0);
        if(!file0.exists()) {
            InnerApiConfigUtil.Ssssss(context0);
        }
        try {
            RandomAccessFile randomAccessFile0 = new RandomAccessFile(file0, "r");
            stringBuilder0 = new StringBuilder();
            while(true) {
                String s = randomAccessFile0.readLine();
                if(s == null) {
                    break;
                }
                stringBuilder0.append(s);
            }
        }
        catch(IOException iOException0) {
            iOException0.printStackTrace();
            return "";
        }
        return stringBuilder0.toString();
    }

    public static void Ssssssss(Context context0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, boolean z) {
    }

    public static void bO(boolean z) {
    }

    private static void bP(boolean z) {
    }

    public static void loadConfig(Context context0) {
    }
}

