package com.amap.api.mapcore.util;

import android.content.Context;

public final class jr {
    id a;
    private static jr b;
    private Context c;
    private int d;
    private boolean e;
    private int f;

    static {
    }

    private jr(Context context0) {
    }

    public static jr a(Context context0) {
        if(jr.b == null) {
            jr.b = new jr(context0);
        }
        return jr.b;
    }

    public final ik a(js js0) throws Throwable {
    }

    public final js a(Context context0, byte[] arr_b, String s, String s1) {
    }

    public final void a(long v, boolean z) {
        this.e = z;
        try {
            gi.a().a(z);
        }
        catch(Throwable unused_ex) {
        }
        this.d = Long.valueOf(v).intValue();
        this.f = 0;
    }
}

