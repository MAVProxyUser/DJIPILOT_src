package com.amap.api.mapcore.util;

import java.util.Map;

public class hc extends gj {
    private byte[] d;
    private String e;

    public hc(byte[] arr_b, String s) {
    }

    private String a() {
    }

    @Override  // com.amap.api.mapcore.util.ii
    public byte[] getEntityBytes() {
    }

    @Override  // com.amap.api.mapcore.util.ii
    public Map getParams() {
        return null;
    }

    @Override  // com.amap.api.mapcore.util.ii
    public Map getRequestHead() {
    }

    @Override  // com.amap.api.mapcore.util.ii
    public String getURL() {
        return String.format("http://logs.amap.com/ws/log/upload?product=%s&type=%s&platform=%s&channel=%s&sign=%s", "1", this.e, "1", "open", this.a());
    }
}

