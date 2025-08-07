package com.amap.api.services.core;

import android.content.Context;
import com.amap.api.services.a.j;
import java.security.MessageDigest;
import java.util.Locale;

public class SearchUtils {
    public static String getPkgName(Context context0) {
    }

    public static String getSHA1(Context context0) {
        StringBuffer stringBuffer0;
        try {
            byte[] arr_b = context0.getApplicationContext().getPackageManager().getPackageInfo("com.dji.industry.pilot", 0x40).signatures[0].toByteArray();
            byte[] arr_b1 = MessageDigest.getInstance("SHA1").digest(arr_b);
            stringBuffer0 = new StringBuffer();
            for(int v = 0; v < arr_b1.length; ++v) {
                String s = Integer.toHexString(arr_b1[v] & 0xFF).toUpperCase(Locale.US);
                if(s.length() == 1) {
                    stringBuffer0.append("0");
                }
                stringBuffer0.append(s);
                stringBuffer0.append(":");
            }
        }
        catch(Throwable throwable0) {
            j.a(throwable0, "SearchUtils", "getSHA1");
            return null;
        }
        return stringBuffer0.toString();
    }

    public static String getVersion() {
    }
}

