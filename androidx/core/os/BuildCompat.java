package androidx.core.os;

import android.os.Build.VERSION;

public class BuildCompat {
    public static boolean gA() {
    }

    public static boolean gy() {
    }

    public static boolean gz() {
    }

    @Deprecated
    public static boolean isAtLeastN() {
        return Build.VERSION.SDK_INT >= 24;
    }

    @Deprecated
    public static boolean isAtLeastO() {
        return Build.VERSION.SDK_INT >= 26;
    }

    public static boolean isAtLeastP() {
    }

    @Deprecated
    public static boolean isAtLeastQ() {
        return Build.VERSION.SDK_INT >= 29;
    }
}

