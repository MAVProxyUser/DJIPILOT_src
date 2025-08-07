package com.amap.api.mapcore.util;

import android.content.Context;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;

public class dg implements Runnable {
    public interface a {
        void a(byte[] arg1, int arg2);
    }

    private Context a;
    private IAMapDelegate b;
    private df c;
    private a d;
    private int e;

    public dg(Context context0, a dg$a0, int v) {
        boolean z = false;
        this.e = 0;
        this.a = context0;
        this.d = dg$a0;
        this.e = v;
        if(this.c == null) {
            Context context1 = this.a;
            if(v == 1) {
                z = true;
            }
            this.c = new df(context1, "", z);
        }
    }

    public dg(Context context0, IAMapDelegate iAMapDelegate0) {
    }

    public void a() {
    }

    public void a(String s) {
    }

    public void b() {
    }

    @Override
    public void run() {
    }
}

