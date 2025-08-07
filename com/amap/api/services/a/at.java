package com.amap.api.services.a;

import android.content.Context;
import android.os.Handler;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IDistanceSearch;
import com.amap.api.services.route.DistanceResult;
import com.amap.api.services.route.DistanceSearch.DistanceQuery;
import com.amap.api.services.route.DistanceSearch.OnDistanceSearchListener;

public class at implements IDistanceSearch {
    private static final String a;
    private Context b;
    private Handler c;
    private OnDistanceSearchListener d;

    static {
    }

    public at(Context context0) {
        this.b = context0.getApplicationContext();
        this.c = t.a();
    }

    static OnDistanceSearchListener a(at at0) {
    }

    private boolean a(DistanceQuery distanceSearch$DistanceQuery0) {
    }

    static Handler b(at at0) {
    }

    @Override  // com.amap.api.services.interfaces.IDistanceSearch
    public DistanceResult calculateRouteDistance(DistanceQuery distanceSearch$DistanceQuery0) throws AMapException {
    }

    @Override  // com.amap.api.services.interfaces.IDistanceSearch
    public void calculateRouteDistanceAsyn(DistanceQuery distanceSearch$DistanceQuery0) {
        aj.a().a(new Runnable(distanceSearch$DistanceQuery0) {
            final DistanceQuery a;
            final at b;

            @Override
            public void run() {
            }
        });
    }

    @Override  // com.amap.api.services.interfaces.IDistanceSearch
    public void setDistanceSearchListener(OnDistanceSearchListener distanceSearch$OnDistanceSearchListener0) {
    }
}

