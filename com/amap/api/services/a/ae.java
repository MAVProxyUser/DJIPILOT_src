package com.amap.api.services.a;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.RideRouteResult;
import com.amap.api.services.route.RouteSearch.RideRouteQuery;

public class ae extends b {
    public ae(Context context0, RideRouteQuery routeSearch$RideRouteQuery0) {
        super(context0, routeSearch$RideRouteQuery0);
    }

    @Override  // com.amap.api.services.a.a
    protected Object a(String s) throws AMapException {
        return this.e(s);
    }

    protected RideRouteResult e(String s) throws AMapException {
    }

    @Override  // com.amap.api.services.a.b
    protected String g() {
    }

    @Override  // com.amap.api.services.a.de
    public String i() {
    }
}

