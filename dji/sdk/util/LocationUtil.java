package dji.sdk.util;

import dji.internal.geofeature.flyforbid.Utils;

public class LocationUtil {
    public static boolean isInChina() {
    }

    public static boolean isInHongKong() {
    }

    public static boolean isInMacau() {
        return Utils.isInMacau();
    }
}

