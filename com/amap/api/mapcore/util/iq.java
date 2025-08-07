package com.amap.api.mapcore.util;

import android.content.Context;

public class iq {
    private Context a;
    private gm b;
    private String c;

    public iq(Context context0, gm gm0, String s) {
    }

    private static String a(Context context0, gm gm0, String s) {
        StringBuilder stringBuilder0 = new StringBuilder();
        try {
            stringBuilder0.append("\"sdkversion\":\"");
            stringBuilder0.append(gm0.c());
            stringBuilder0.append("\",\"product\":\"");
            stringBuilder0.append(gm0.a());
            stringBuilder0.append("\",\"nt\":\"");
            stringBuilder0.append(gg.e(context0));
            stringBuilder0.append("\",\"details\":");
            stringBuilder0.append(s);
            return stringBuilder0.toString();
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
            return stringBuilder0.toString();
        }
    }

    byte[] a() {
    }
}

