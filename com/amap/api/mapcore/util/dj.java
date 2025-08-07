package com.amap.api.mapcore.util;

import android.text.TextUtils;

public class dj {
    int a;
    int[] b;
    int c;
    int d;
    String e;
    String f;
    String g;

    public dj(int v, int[] arr_v, String s, String s1, String s2) {
        this.a = v;
        this.b = arr_v;
        this.e = s;
        this.f = s1;
        this.g = s2;
        if(TextUtils.isEmpty(s)) {
            s = s1;
        }
        this.c = -1000;
        if("regions".equals(s)) {
            this.c = 1001;
        }
        else if("water".equals(s)) {
            this.c = 1002;
        }
        else if("buildings".equals(s)) {
            this.c = 1003;
        }
        else if("roads".equals(s)) {
            this.c = 1004;
        }
        else if("labels".equals(s)) {
            this.c = 1005;
        }
        else if("borders".equals(s)) {
            this.c = 1006;
        }
        this.d = v * 1000 + arr_v.hashCode();
    }
}

