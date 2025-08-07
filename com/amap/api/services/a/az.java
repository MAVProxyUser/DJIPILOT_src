package com.amap.api.services.a;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IRoutePOISearch;
import com.amap.api.services.routepoisearch.RoutePOISearch.OnRoutePOISearchListener;
import com.amap.api.services.routepoisearch.RoutePOISearchQuery;
import com.amap.api.services.routepoisearch.RoutePOISearchResult;

public class az implements IRoutePOISearch {
    private RoutePOISearchQuery a;
    private Context b;
    private OnRoutePOISearchListener c;
    private Handler d;

    public az(Context context0, RoutePOISearchQuery routePOISearchQuery0) {
    }

    static Handler a(az az0) {
    }

    private boolean a() {
    }

    static OnRoutePOISearchListener b(az az0) {
    }

    @Override  // com.amap.api.services.interfaces.IRoutePOISearch
    public RoutePOISearchQuery getQuery() {
        return this.a;
    }

    @Override  // com.amap.api.services.interfaces.IRoutePOISearch
    public RoutePOISearchResult searchRoutePOI() throws AMapException {
        try {
            r.a(this.b);
            if(this.a()) {
                RoutePOISearchQuery routePOISearchQuery0 = this.a.clone();
                return (RoutePOISearchResult)new ag(this.b, routePOISearchQuery0).c();
            }
            throw new AMapException("无效的参数 - IllegalArgumentException");
        }
        catch(AMapException aMapException0) {
            j.a(aMapException0, "RoutePOISearchCore", "searchRoutePOI");
            throw aMapException0;
        }
    }

    @Override  // com.amap.api.services.interfaces.IRoutePOISearch
    public void searchRoutePOIAsyn() {
        aj.a().a(new Runnable() {
            final az a;

            @Override
            public void run() {
                com.amap.api.services.a.t.j t$j0;
                Message message0 = az.a(this.a).obtainMessage();
                message0.arg1 = 14;
                Bundle bundle0 = new Bundle();
                RoutePOISearchResult routePOISearchResult0 = null;
                try {
                    routePOISearchResult0 = this.a.searchRoutePOI();
                    bundle0.putInt("errorCode", 1000);
                }
                catch(AMapException aMapException0) {
                    try {
                        bundle0.putInt("errorCode", aMapException0.getErrorCode());
                    }
                    catch(Throwable throwable0) {
                        goto label_12;
                    }
                    t$j0 = new com.amap.api.services.a.t.j();
                    goto label_20;
                }
                catch(Throwable throwable0) {
                label_12:
                    com.amap.api.services.a.t.j t$j1 = new com.amap.api.services.a.t.j();
                    t$j1.b = az.b(this.a);
                    t$j1.a = routePOISearchResult0;
                    message0.obj = t$j1;
                    message0.setData(bundle0);
                    az.a(this.a).sendMessage(message0);
                    throw throwable0;
                }
                t$j0 = new com.amap.api.services.a.t.j();
            label_20:
                t$j0.b = az.b(this.a);
                t$j0.a = routePOISearchResult0;
                message0.obj = t$j0;
                message0.setData(bundle0);
                az.a(this.a).sendMessage(message0);
            }
        });
    }

    @Override  // com.amap.api.services.interfaces.IRoutePOISearch
    public void setQuery(RoutePOISearchQuery routePOISearchQuery0) {
        this.a = routePOISearchQuery0;
    }

    @Override  // com.amap.api.services.interfaces.IRoutePOISearch
    public void setRoutePOISearchListener(OnRoutePOISearchListener routePOISearch$OnRoutePOISearchListener0) {
    }
}

