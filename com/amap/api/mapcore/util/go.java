package com.amap.api.mapcore.util;

import java.util.Map;

class go extends ii {
    private Map d;
    private String e;
    private Map f;

    void a(String s) {
    }

    void a(Map map0) {
    }

    void b(Map map0) {
        this.f.clear();
        this.f.putAll(map0);
    }

    @Override  // com.amap.api.mapcore.util.ii
    public Map getParams() {
        return this.f;
    }

    @Override  // com.amap.api.mapcore.util.ii
    public Map getRequestHead() {
    }

    @Override  // com.amap.api.mapcore.util.ii
    public String getURL() {
    }
}

