package com.amap.api.mapcore.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.Map;

public class ih extends id {
    static class a extends Handler {
        public a() {
        }

        private a(Looper looper0) {
        }

        a(Looper looper0, com.amap.api.mapcore.util.ih.1 ih$10) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    private static ih c;
    private jj d;
    private Handler e;

    private ih(boolean z, int v) {
        if(z) {
            try {
                this.d = jj.b(v);
            label_2:
                if(Looper.myLooper() == null) {
                    this.e = new a(Looper.getMainLooper(), null);
                    return;
                }
                this.e = new a();
            }
            catch(Throwable throwable0) {
                hd.c(throwable0, "NetManger", "NetManger1");
                throwable0.printStackTrace();
            }
            return;
        }
        goto label_2;
    }

    public static ih a(boolean z) {
    }

    private static ih a(boolean z, int v) {
    }

    private void a(gb gb0, ij ij0) {
    }

    static void a(ih ih0, gb gb0, ij ij0) {
    }

    static void a(ih ih0, ik ik0, ij ij0) {
    }

    private void a(ik ik0, ij ij0) {
        ij0.a(ik0.b, ik0.a);
        im im0 = new im();
        im0.b = ij0;
        Message message0 = Message.obtain();
        message0.obj = im0;
        message0.what = 0;
        this.e.sendMessage(message0);
    }

    public static ih b() {
    }

    public Map b(ii ii0, boolean z) throws gb {
    }

    public Map b(ii ii0, boolean z, int v) throws gb {
    }

    @Override  // com.amap.api.mapcore.util.id
    public byte[] b(ii ii0) throws gb {
    }

    public ik c(ii ii0, boolean z) throws gb {
    }

    public ik c(ii ii0, boolean z, int v) throws gb {
    }

    public byte[] d(ii ii0) throws gb {
    }

    public byte[] e(ii ii0) throws gb {
    }

    class com.amap.api.mapcore.util.ih.1 extends jk {
        final ii a;
        final boolean b;
        final ij c;
        final ih d;

        @Override  // com.amap.api.mapcore.util.jk
        public void runTask() {
        }
    }

}

