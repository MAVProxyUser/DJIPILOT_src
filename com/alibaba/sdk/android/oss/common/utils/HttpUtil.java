package com.alibaba.sdk.android.oss.common.utils;

import java.util.Map.Entry;
import java.util.Map;

public class HttpUtil {
    public static String Kkkkkkkkkkkkkkkkkkkkkkkkk(String s, String s1) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, String s) {
        if(map0 != null && !map0.isEmpty()) {
            StringBuilder stringBuilder0 = new StringBuilder();
            int v = 1;
            for(Object object0: map0.entrySet()) {
                String s1 = (String)((Map.Entry)object0).getKey();
                String s2 = (String)((Map.Entry)object0).getValue();
                if(v == 0) {
                    stringBuilder0.append("&");
                }
                stringBuilder0.append(HttpUtil.Kkkkkkkkkkkkkkkkkkkkkkkkk(s1, s));
                if(s2 != null) {
                    stringBuilder0.append("=");
                    stringBuilder0.append(HttpUtil.Kkkkkkkkkkkkkkkkkkkkkkkkk(s2, s));
                }
                v = 0;
            }
            return stringBuilder0.toString();
        }
        return null;
    }
}

