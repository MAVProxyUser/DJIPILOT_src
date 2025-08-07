package com.amap.api.services.a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

public class dd extends da {
    static class a extends Handler {
        public a() {
        }

        private a(Looper looper0) {
            super(looper0);
        }

        a(Looper looper0, com.amap.api.services.a.dd.1 dd$10) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    private static dd c;
    private ec d;
    private Handler e;

    private dd(boolean z, int v) {
    }

    public static dd a(boolean z) {
    }

    private static dd a(boolean z, int v) {
    }

    private void a(bf bf0, df df0) {
    }

    static void a(dd dd0, bf bf0, df df0) {
        dd0.a(bf0, df0);
    }

    static void a(dd dd0, dg dg0, df df0) {
    }

    private void a(dg dg0, df df0) {
        df0.a(dg0.b, dg0.a);
        dh dh0 = new dh();
        dh0.b = df0;
        Message message0 = Message.obtain();
        message0.obj = dh0;
        message0.what = 0;
        this.e.sendMessage(message0);
    }

    public dg b(de de0, boolean z) throws bf {
        int v = dc.a(2, de0);
        try {
            dg dg0 = this.b(de0, z, v);
            return dg0 != null && dg0.a != null && dg0.a.length > 0 || !dc.a(v) ? dg0 : this.b(de0, z, 3);
        }
        catch(bf bf0) {
            if(dc.a(v)) {
                return dc.a(v) ? this.b(de0, z, 3) : null;
            }
            throw bf0;
        }
    }

    public dg b(de de0, boolean z, int v) throws bf {
    }

    @Override  // com.amap.api.services.a.da
    public byte[] b(de de0) throws bf {
    }

    class com.amap.api.services.a.dd.1 extends ed {
        final de a;
        final boolean b;
        final df c;
        final dd d;

        @Override  // com.amap.api.services.a.ed
        public void a() {
        }
    }

}

