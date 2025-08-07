package com.loc;

import android.content.Context;
import android.text.TextUtils;

public final class bf {
    private Context a;
    private String b;
    private String c;
    private String d;
    private String e;

    public bf(Context context0, String s, String s1, String s2) throws j {
        if(!TextUtils.isEmpty(s2) && s2.length() <= 0x100) {
            this.a = context0.getApplicationContext();
            this.c = s;
            this.d = s1;
            this.b = s2;
            return;
        }
        throw new j("无效的参数 - IllegalArgumentException");
    }

    public final void a(String s) throws j {
        if(!TextUtils.isEmpty(s) && s.length() <= 0x10000) {
            this.e = s;
            return;
        }
        throw new j("无效的参数 - IllegalArgumentException");
    }

    public final byte[] a() {
    }
}

