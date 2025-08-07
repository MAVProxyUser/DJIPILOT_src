package com.dji.mobileinfra.cloudcontrol;

import android.content.Context;

final class c {
    static String a(Context context0) {
    }

    static String a(Context context0, String s) {
        try {
            Object object0 = context0.getPackageManager().getApplicationInfo("com.dji.industry.pilot", 0x80).metaData.get(s);
            if((object0 instanceof String)) {
                return (String)object0;
            }
            if((object0 instanceof Integer)) {
                return object0.toString();
            }
        }
        catch(Exception unused_ex) {
        }
        return "";
    }

    static String b(Context context0) {
    }
}

