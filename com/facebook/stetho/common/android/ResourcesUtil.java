package com.facebook.stetho.common.android;

import android.content.res.Resources.NotFoundException;
import android.content.res.Resources;

public class ResourcesUtil {
    private static String getFallbackIdString(int v) {
    }

    public static String getIdString(Resources resources0, int v) throws Resources.NotFoundException {
    }

    public static String getIdStringQuietly(Object object0, Resources resources0, int v) {
    }

    private static int getResourcePackageId(int v) {
        return v >>> 24 & 0xFF;
    }
}

