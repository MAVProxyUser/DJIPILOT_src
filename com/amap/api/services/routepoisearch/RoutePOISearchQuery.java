package com.amap.api.services.routepoisearch;

import com.amap.api.services.core.LatLonPoint;
import java.util.List;

public class RoutePOISearchQuery implements Cloneable {
    private LatLonPoint a;
    private LatLonPoint b;
    private int c;
    private RoutePOISearchType d;
    private int e;
    private List f;

    public RoutePOISearchQuery(LatLonPoint latLonPoint0, LatLonPoint latLonPoint1, int v, RoutePOISearchType routePOISearch$RoutePOISearchType0, int v1) {
    }

    public RoutePOISearchQuery(List list0, RoutePOISearchType routePOISearch$RoutePOISearchType0, int v) {
    }

    public RoutePOISearchQuery clone() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    public LatLonPoint getFrom() {
        return this.a;
    }

    public int getMode() {
    }

    public List getPolylines() {
    }

    public int getRange() {
    }

    public RoutePOISearchType getSearchType() {
    }

    public LatLonPoint getTo() {
        return this.b;
    }
}

