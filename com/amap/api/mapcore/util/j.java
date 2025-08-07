package com.amap.api.mapcore.util;

import android.content.Context;
import java.util.Map;

public class j extends fu {
    public static class a {
        public int a;
        public String b;
        public String c;
        public boolean d;

    }

    private int[] h;

    public j(Context context0, String s) {
    }

    protected a a(String s) throws ft {
    }

    @Override  // com.amap.api.mapcore.util.fu
    protected String a() {
        return null;
    }

    @Override  // com.amap.api.mapcore.util.fu
    protected Object b(String s) throws ft {
    }

    @Override  // com.amap.api.mapcore.util.ii
    public String getIPV6URL() {
        return eq.a(this.getURL());
    }

    @Override  // com.amap.api.mapcore.util.dp
    public Map getParams() {
    }

    @Override  // com.amap.api.mapcore.util.dp
    public Map getRequestHead() {
    }

    @Override  // com.amap.api.mapcore.util.ii
    public String getURL() {
        return "http://restapi.amap.com/v4" + this.g;
    }

    @Override  // com.amap.api.mapcore.util.ii
    public boolean isSupportIPV6() {
    }
}

