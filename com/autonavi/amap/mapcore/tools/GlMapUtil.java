package com.autonavi.amap.mapcore.tools;

import android.content.Context;
import android.content.pm.PackageManager.NameNotFoundException;

public class GlMapUtil {
    public static final int AMAP_ENGINE_TYPE_DISPLAY_EXTERNAL_1;
    public static final int AMAP_ENGINE_TYPE_DISPLAY_EXTERNAL_1_EAGLE_EYE;
    public static final int AMAP_ENGINE_TYPE_DISPLAY_EXTERNAL_2;
    public static final int AMAP_ENGINE_TYPE_DISPLAY_EXTERNAL_2_EAGLE_EYE;
    public static final int AMAP_ENGINE_TYPE_DISPLAY_EXTERNAL_3;
    public static final int AMAP_ENGINE_TYPE_DISPLAY_EXTERNAL_3_EAGLE_EYE;
    public static final int AN_ENGINE_ID_DISPLAY_EXTERNAL_1;
    public static final int AN_ENGINE_ID_DISPLAY_EXTERNAL_1_EAGLE_EYE;
    public static final int AN_ENGINE_ID_DISPLAY_EXTERNAL_2;
    public static final int AN_ENGINE_ID_DISPLAY_EXTERNAL_2_EAGLE_EYE;
    public static final int AN_ENGINE_ID_DISPLAY_EXTERNAL_3;
    public static final int AN_ENGINE_ID_DISPLAY_EXTERNAL_3_EAGLE_EYE;
    public static final int AN_ENGINE_ID_EAGLE_EYE;
    public static final int AN_ENGINE_ID_INVALID;
    public static final int AN_ENGINE_ID_MAIN;
    public static final int DEVICE_DISPLAY_DPI_HIGH;
    public static final int DEVICE_DISPLAY_DPI_LOW;
    public static final int DEVICE_DISPLAY_DPI_MEDIAN;
    public static final int DEVICE_DISPLAY_DPI_NORMAL;
    public static final int DEVICE_DISPLAY_DPI_XHIGH;
    public static final int DEVICE_DISPLAY_DPI_XXHIGH;

    public static byte[] decodeAssetResData(Context context0, String s) {
    }

    public static int dipToPixel(Context context0, int v) {
    }

    public static String getAppVersionName(Context context0) {
        try {
            return context0.getPackageManager().getPackageInfo("com.dji.industry.pilot", 0).versionName;
        }
        catch(PackageManager.NameNotFoundException unused_ex) {
            return "";
        }
    }

    public static String getString(Context context0, int v) {
    }

    public static boolean isAssic(String s) {
    }

    public static int spToPixel(Context context0, int v) {
    }
}

