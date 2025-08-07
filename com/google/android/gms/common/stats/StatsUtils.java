package com.google.android.gms.common.stats;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager.WakeLock;
import android.os.Process;
import android.text.TextUtils;
import java.util.List;

public class StatsUtils {
    public static String getEventKey(Context context0, Intent intent0) {
    }

    public static String getEventKey(PowerManager.WakeLock powerManager$WakeLock0, String s) {
        String s1 = String.valueOf(((long)Process.myPid()) << 0x20 | ((long)System.identityHashCode(powerManager$WakeLock0)));
        if(TextUtils.isEmpty(s)) {
            s = "";
        }
        String s2 = String.valueOf(s);
        return s2.length() == 0 ? new String(s1) : s1 + s2;
    }

    static List zza(List list0) {
    }

    // String Decryptor: 1 succeeded, 0 failed
    static String zzi(String s) {
    }
}

