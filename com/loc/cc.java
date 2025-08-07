package com.loc;

import android.os.SystemClock;
import java.util.List;

public final class cc {
    public static final class a {
        public dg a;
        public List b;
        public long c;
        public long d;
        public boolean e;
        public long f;
        public byte g;
        public String h;
        public List i;
        public boolean j;

    }

    private cb a;
    private cd b;
    private long c;
    private dg d;
    private by e;
    private dg f;
    private static volatile cc g;
    private static Object h;

    static {
    }

    private cc() {
        this.f = new dg();
        this.a = new cb();
        this.b = new cd();
        this.e = new by();
    }

    public static cc a() {
    }

    public final ce a(a cc$a0) {
        ce ce0 = null;
        if(cc$a0 == null) {
            return null;
        }
        long v = System.currentTimeMillis();
        long v1 = SystemClock.elapsedRealtime();
        if(this.d == null || ((cc$a0.a.a(this.d) >= 10.0))) {
            com.loc.cb.a cb$a0 = this.a.a(cc$a0.a, cc$a0.j, cc$a0.g, cc$a0.h, cc$a0.i);
            List list0 = this.b.a(cc$a0.a, cc$a0.b, cc$a0.e, cc$a0.d, v);
            if(cb$a0 != null || list0 != null) {
                dg dg0 = this.f;
                dg0.k = cc$a0.f;
                dg0.b = cc$a0.f;
                dg0.c = v;
                dg0.e = cc$a0.a.e;
                dg0.d = cc$a0.a.d;
                dg0.f = cc$a0.a.f;
                dg0.i = cc$a0.a.i;
                dg0.g = cc$a0.a.g;
                dg0.h = cc$a0.a.h;
                ce0 = new ce(0, this.e.a(this.f, cb$a0, cc$a0.c, list0));
            }
            this.d = cc$a0.a;
            this.c = v1;
        }
        return ce0;
    }
}

