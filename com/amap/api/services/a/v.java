package com.amap.api.services.a;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.nearby.NearbySearch.NearbyQuery;
import com.amap.api.services.nearby.NearbySearchResult;

public class v extends b {
    private Context i;
    private NearbyQuery j;

    public v(Context context0, NearbyQuery nearbySearch$NearbyQuery0) {
    }

    @Override  // com.amap.api.services.a.a
    protected Object a(String s) throws AMapException {
    }

    protected NearbySearchResult e(String s) throws AMapException {
    }

    @Override  // com.amap.api.services.a.b
    protected String g() {
    }

    @Override  // com.amap.api.services.a.de
    public String i() {
        return "http://yuntuapi.amap.com/nearby/around";
    }
}

