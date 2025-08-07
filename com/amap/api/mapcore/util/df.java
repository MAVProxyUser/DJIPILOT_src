package com.amap.api.mapcore.util;

import android.content.Context;
import java.util.Map;

public class df extends fu {
    public static class a {
        public byte[] a;
        public int b;

    }

    private String h;
    private boolean i;

    public df(Context context0, String s) {
    }

    public df(Context context0, String s, boolean z) {
    }

    protected a a(String s) throws ft {
    }

    protected a a(byte[] arr_b) throws ft {
    }

    @Override  // com.amap.api.mapcore.util.fu
    protected String a() {
    }

    @Override  // com.amap.api.mapcore.util.fu
    protected Object b(String s) throws ft {
    }

    @Override  // com.amap.api.mapcore.util.fu
    protected Object b(byte[] arr_b) throws ft {
    }

    public void c(String s) {
        this.h = s;
    }

    @Override  // com.amap.api.mapcore.util.ii
    public String getIPV6URL() {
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

