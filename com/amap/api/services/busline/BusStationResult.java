package com.amap.api.services.busline;

import java.util.ArrayList;
import java.util.List;

public final class BusStationResult {
    private int a;
    private ArrayList b;
    private BusStationQuery c;
    private List d;
    private List e;

    private BusStationResult(BusStationQuery busStationQuery0, int v, List list0, List list1, ArrayList arrayList0) {
    }

    private int a(int v) {
    }

    public static BusStationResult createPagedResult(BusStationQuery busStationQuery0, int v, List list0, List list1, ArrayList arrayList0) {
    }

    public List getBusStations() {
    }

    public int getPageCount() {
    }

    public BusStationQuery getQuery() {
    }

    public List getSearchSuggestionCities() {
    }

    public List getSearchSuggestionKeywords() {
        return this.d;
    }
}

