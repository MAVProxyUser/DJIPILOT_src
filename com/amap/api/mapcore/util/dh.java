package com.amap.api.mapcore.util;

import android.content.Context;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class dh extends fu {
    public static class a {
        public byte[] a;
        public int b;

        public a() {
            this.b = -1;
        }
    }

    public dh(Context context0, String s) {
        super(context0, s);
        this.g = "/map/styles";
    }

    protected a a(byte[] arr_b) throws ft {
        a dh$a0 = new a();
        dh$a0.a = arr_b;
        return dh$a0;
    }

    @Override  // com.amap.api.mapcore.util.fu
    protected String a() {
    }

    public void a(String s) {
    }

    @Override  // com.amap.api.mapcore.util.fu
    protected Object b(String s) throws ft {
    }

    @Override  // com.amap.api.mapcore.util.fu
    protected Object b(byte[] arr_b) throws ft {
    }

    protected a c(String s) throws ft {
    }

    @Override  // com.amap.api.mapcore.util.ii
    public String getIPV6URL() {
    }

    @Override  // com.amap.api.mapcore.util.dp
    public Map getParams() {
    }

    @Override  // com.amap.api.mapcore.util.dp
    public Map getRequestHead() {
        gm gm0 = eq.e();
        Map map0 = new HashMap(16);
        map0.put("User-Agent", m.c);
        map0.put("Accept-Encoding", "gzip");
        map0.put("platinfo", String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s", (gm0 == null ? null : gm0.b()), "3dmap"));
        map0.put("x-INFO", gf.a(this.f));
        map0.put("key", gc.f(this.f));
        map0.put("logversion", "2.1");
        return map0;
    }

    @Override  // com.amap.api.mapcore.util.ii
    public String getURL() {
    }

    @Override  // com.amap.api.mapcore.util.ii
    public boolean isSupportIPV6() {
        return true;
    }
}

