package com.amap.api.services.a;

import android.content.Context;
import android.os.Handler;
import com.amap.api.services.busline.BusStationQuery;
import com.amap.api.services.busline.BusStationResult;
import com.amap.api.services.busline.BusStationSearch.OnBusStationSearchListener;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IBusStationSearch;
import java.util.ArrayList;

public class ar implements IBusStationSearch {
    private Context a;
    private OnBusStationSearchListener b;
    private BusStationQuery c;
    private BusStationQuery d;
    private ArrayList e;
    private int f;
    private Handler g;

    public ar(Context context0, BusStationQuery busStationQuery0) {
    }

    static OnBusStationSearchListener a(ar ar0) {
    }

    private void a(BusStationResult busStationResult0) {
    }

    private boolean a() {
        BusStationQuery busStationQuery0 = this.c;
        return busStationQuery0 == null ? false : j.a(busStationQuery0.getQueryString()) ^ 1;
    }

    private boolean a(int v) {
    }

    static Handler b(ar ar0) {
    }

    private BusStationResult b(int v) {
    }

    @Override  // com.amap.api.services.interfaces.IBusStationSearch
    public BusStationQuery getQuery() {
    }

    @Override  // com.amap.api.services.interfaces.IBusStationSearch
    public BusStationResult searchBusStation() throws AMapException {
        BusStationResult busStationResult0;
        try {
            r.a(this.a);
            if(this.a()) {
                if(!this.c.weakEquals(this.d)) {
                    this.d = this.c.clone();
                    this.f = 0;
                    if(this.e != null) {
                        this.e.clear();
                    }
                }
                if(this.f == 0) {
                    busStationResult0 = (BusStationResult)new d(this.a, this.c).c();
                    this.f = busStationResult0.getPageCount();
                    this.a(busStationResult0);
                    return busStationResult0;
                }
                busStationResult0 = this.b(this.c.getPageNumber());
                if(busStationResult0 == null) {
                    busStationResult0 = (BusStationResult)new d(this.a, this.c).c();
                    this.e.set(this.c.getPageNumber(), busStationResult0);
                }
                return busStationResult0;
            }
            throw new AMapException("无效的参数 - IllegalArgumentException");
        }
        catch(AMapException aMapException0) {
            j.a(aMapException0, "BusStationSearch", "searchBusStation");
            throw new AMapException("");
        }
        catch(Throwable throwable0) {
            j.a(throwable0, "BusStationSearch", "searchBusStation");
            return null;
        }
    }

    @Override  // com.amap.api.services.interfaces.IBusStationSearch
    public void searchBusStationAsyn() {
        try {
            aj.a().a(new Runnable() {
                final ar a;

                @Override
                public void run() {
                }
            });
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    @Override  // com.amap.api.services.interfaces.IBusStationSearch
    public void setOnBusStationSearchListener(OnBusStationSearchListener busStationSearch$OnBusStationSearchListener0) {
    }

    @Override  // com.amap.api.services.interfaces.IBusStationSearch
    public void setQuery(BusStationQuery busStationQuery0) {
    }
}

