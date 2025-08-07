package com.amap.api.services.routepoisearch;

import java.util.ArrayList;
import java.util.List;

public class RoutePOISearchResult {
    private List a;
    private RoutePOISearchQuery b;

    public RoutePOISearchResult(ArrayList arrayList0, RoutePOISearchQuery routePOISearchQuery0) {
        this.a = new ArrayList();
        this.a = arrayList0;
        this.b = routePOISearchQuery0;
    }

    public RoutePOISearchQuery getQuery() {
    }

    public List getRoutePois() {
        return this.a;
    }
}

