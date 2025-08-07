package com.dji.scan.zxing;

import android.content.Intent;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

public final class DecodeFormatManager {
    private static final Map hmA;
    private static final Pattern hms;
    static final Set hmt;
    static final Set hmu;
    private static final Set hmv;
    static final Set hmw;
    static final Set hmx;
    static final Set hmy;
    static final Set hmz;

    static {
    }

    public static Set Wwwwwwwwwwwwwwww(Intent intent0) {
        String s = intent0.getStringExtra("SCAN_FORMATS");
        return s == null ? DecodeFormatManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null, intent0.getStringExtra("SCAN_MODE")) : DecodeFormatManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Arrays.asList(DecodeFormatManager.hms.split(s)), intent0.getStringExtra("SCAN_MODE"));
    }

    private static Set Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Iterable iterable0, String s) {
    }
}

