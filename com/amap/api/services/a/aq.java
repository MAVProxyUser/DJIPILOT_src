package com.amap.api.services.a;

import android.content.Context;
import android.os.Handler;
import com.amap.api.services.busline.BusLineQuery;
import com.amap.api.services.busline.BusLineResult;
import com.amap.api.services.busline.BusLineSearch.OnBusLineSearchListener;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IBusLineSearch;
import java.util.ArrayList;

public class aq implements IBusLineSearch {
    private Context a;
    private OnBusLineSearchListener b;
    private BusLineQuery c;
    private BusLineQuery d;
    private int e;
    private ArrayList f;
    private Handler g;

    public aq(Context context0, BusLineQuery busLineQuery0) {
    }

    static OnBusLineSearchListener a(aq aq0) {
    }

    private void a(BusLineResult busLineResult0) {
    }

    private boolean a() {
        BusLineQuery busLineQuery0 = this.c;
        return busLineQuery0 == null ? false : j.a(busLineQuery0.getQueryString()) ^ 1;
    }

    private boolean a(int v) {
        return v < this.e && v >= 0;
    }

    static Handler b(aq aq0) {
    }

    private BusLineResult b(int v) {
        if(this.a(v)) {
            return (BusLineResult)this.f.get(v);
        }
        throw new IllegalArgumentException("page out of range");
    }

    @Override  // com.amap.api.services.interfaces.IBusLineSearch
    public BusLineQuery getQuery() {
        return this.c;
    }

    @Override  // com.amap.api.services.interfaces.IBusLineSearch
    public BusLineResult searchBusLine() throws AMapException {
    }

    @Override  // com.amap.api.services.interfaces.IBusLineSearch
    public void searchBusLineAsyn() {

        class com.amap.api.services.a.aq.1 implements Runnable {
            final aq a;

            com.amap.api.services.a.aq.1(aq aq0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.amap.api.services.interfaces.IBusLineSearch
    public void setOnBusLineSearchListener(OnBusLineSearchListener busLineSearch$OnBusLineSearchListener0) {
        this.b = busLineSearch$OnBusLineSearchListener0;
    }

    @Override  // com.amap.api.services.interfaces.IBusLineSearch
    public void setQuery(BusLineQuery busLineQuery0) {
    }
}

