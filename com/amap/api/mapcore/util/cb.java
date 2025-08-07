package com.amap.api.mapcore.util;

import java.util.Hashtable;
import java.util.Map;

public class cb extends dp {
    private String d;

    public cb(String s) {
        this.d = s;
    }

    @Override  // com.amap.api.mapcore.util.ii
    public String getIPV6URL() {
        return this.getURL();
    }

    @Override  // com.amap.api.mapcore.util.dp
    public Map getParams() {
    }

    @Override  // com.amap.api.mapcore.util.dp
    public Map getRequestHead() {
        Map map0 = new Hashtable(0x20);
        map0.put("User-Agent", "MAC=channel:amapapi");
        return map0;
    }

    @Override  // com.amap.api.mapcore.util.ii
    public String getURL() {
    }

    @Override  // com.amap.api.mapcore.util.ii
    public boolean isSupportIPV6() {
    }
}

