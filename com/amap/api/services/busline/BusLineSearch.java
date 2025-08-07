package com.amap.api.services.busline;

import android.content.Context;
import com.amap.api.services.a.aq;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IBusLineSearch;

public class BusLineSearch {
    public interface OnBusLineSearchListener {
        void onBusLineSearched(BusLineResult arg1, int arg2);
    }

    private IBusLineSearch a;

    public BusLineSearch(Context context0, BusLineQuery busLineQuery0) {
        this.a = null;
        if(this.a == null) {
            try {
                this.a = new aq(context0, busLineQuery0);
            }
            catch(Exception exception0) {
                exception0.printStackTrace();
            }
            return;
        }
    }

    public BusLineQuery getQuery() {
        return this.a == null ? null : this.a.getQuery();
    }

    public BusLineResult searchBusLine() throws AMapException {
    }

    public void searchBusLineAsyn() {
    }

    public void setOnBusLineSearchListener(OnBusLineSearchListener busLineSearch$OnBusLineSearchListener0) {
        IBusLineSearch iBusLineSearch0 = this.a;
        if(iBusLineSearch0 != null) {
            iBusLineSearch0.setOnBusLineSearchListener(busLineSearch$OnBusLineSearchListener0);
        }
    }

    public void setQuery(BusLineQuery busLineQuery0) {
    }
}

