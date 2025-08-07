package com.amap.api.services.a;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.traffic.CircleTrafficQuery;
import com.amap.api.services.traffic.TrafficStatusResult;

public class e extends b {
    public e(Context context0, CircleTrafficQuery circleTrafficQuery0) {
    }

    @Override  // com.amap.api.services.a.a
    protected Object a(String s) throws AMapException {
    }

    protected TrafficStatusResult e(String s) throws AMapException {
        return q.p(s);
    }

    @Override  // com.amap.api.services.a.b
    protected String g() {
    }

    @Override  // com.amap.api.services.a.de
    public String i() {
    }
}

