package com.amap.api.mapcore.util;

import android.content.Context;
import com.amap.api.maps.AMap;
import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class bj {
    private static bj a;
    private jj b;
    private LinkedHashMap c;
    private boolean d;

    private bj(boolean z, int v) {
        this.c = new LinkedHashMap();
        this.d = true;
        if(z) {
            try {
                this.b = jj.a(v);
            }
            catch(Throwable throwable0) {
                throwable0.printStackTrace();
            }
            return;
        }
    }

    public static bj a(int v) {
    }

    private static bj a(boolean z, int v) {
    }

    public void a() {
        LinkedHashMap linkedHashMap0 = this.c;
        synchronized(linkedHashMap0) {
            if(this.c.size() < 1) {
                return;
            }
            for(Object object0: this.c.entrySet()) {
                ((Map.Entry)object0).getKey();
                ((bf)((Map.Entry)object0).getValue()).a();
            }
            this.c.clear();
            return;
        }
    }

    public void a(bi bi0) {
    }

    public void a(bi bi0, Context context0, AMap aMap0) throws gb {
    }

    public void b() {
    }

    public void b(bi bi0) {
    }

    public static void c() {
    }
}

