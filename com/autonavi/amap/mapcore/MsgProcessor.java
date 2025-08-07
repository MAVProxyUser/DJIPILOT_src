package com.autonavi.amap.mapcore;

import android.content.Context;
import com.amap.api.mapcore.util.hn;

public class MsgProcessor {
    private static hn mDelegate;

    static {
    }

    public static native int nativeInit(Context arg0) {
    }

    public static void nativeInitInfo(Context context0, boolean z, String s, String s1, String s2, String[] arr_s) {
        MsgProcessor.mDelegate.a(context0, z, s, s1, s2, arr_s);
        MsgProcessor.nativeInit(context0);
    }

    public static void nativeMsgProcessor(String s, String s1) {
    }
}

