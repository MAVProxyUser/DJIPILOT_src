package com.google.android.gms.common.util;

import android.os.Build.VERSION;

public final class PlatformVersion {
    public static boolean isAtLeastHoneycomb() {
    }

    public static boolean isAtLeastHoneycombMR1() {
        return true;
    }

    public static boolean isAtLeastIceCreamSandwich() {
    }

    public static boolean isAtLeastIceCreamSandwichMR1() {
    }

    public static boolean isAtLeastJellyBean() {
    }

    public static boolean isAtLeastJellyBeanMR1() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static boolean isAtLeastJellyBeanMR2() {
        return Build.VERSION.SDK_INT >= 18;
    }

    public static boolean isAtLeastKitKat() {
    }

    public static boolean isAtLeastKitKatWatch() {
    }

    public static boolean isAtLeastLollipop() {
        return Build.VERSION.SDK_INT >= 21;
    }

    public static boolean isAtLeastLollipopMR1() {
    }

    public static boolean isAtLeastM() {
    }

    public static boolean isAtLeastN() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static boolean isAtLeastO() {
    }

    public static boolean isAtLeastP() {
    }

    public static boolean isAtLeastQ() {
    }
}

