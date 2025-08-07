package com.amap.api.services.busline;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IBusStationSearch;

public class BusStationSearch {
    public interface OnBusStationSearchListener {
        void onBusStationSearched(BusStationResult arg1, int arg2);
    }

    private IBusStationSearch a;

    public BusStationSearch(Context context0, BusStationQuery busStationQuery0) {
    }

    public BusStationQuery getQuery() {
    }

    public BusStationResult searchBusStation() throws AMapException {
    }

    public void searchBusStationAsyn() {
    }

    public void setOnBusStationSearchListener(OnBusStationSearchListener busStationSearch$OnBusStationSearchListener0) {
    }

    public void setQuery(BusStationQuery busStationQuery0) {
    }
}

