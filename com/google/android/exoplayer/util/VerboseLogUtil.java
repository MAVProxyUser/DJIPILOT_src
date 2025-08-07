package com.google.android.exoplayer.util;

public final class VerboseLogUtil {
    private static volatile boolean enableAllTags;
    private static volatile String[] enabledTags;

    public static boolean areAllTagsEnabled() {
    }

    public static boolean isTagEnabled(String s) {
        if(VerboseLogUtil.enableAllTags) {
            return true;
        }
        String[] arr_s = VerboseLogUtil.enabledTags;
        if(arr_s != null && arr_s.length != 0) {
            for(int v = 0; v < arr_s.length; ++v) {
                if(arr_s[v].equals(s)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void setEnableAllTags(boolean z) {
    }

    public static void setEnabledTags(String[] arr_s) {
    }
}

