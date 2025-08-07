package com.amap.api.services.poisearch;

import java.util.ArrayList;
import java.util.List;

public final class PoiResult {
    private int a;
    private ArrayList b;
    private Query c;
    private SearchBound d;
    private List e;
    private List f;
    private int g;

    private PoiResult(Query poiSearch$Query0, SearchBound poiSearch$SearchBound0, List list0, List list1, int v, int v1, ArrayList arrayList0) {
    }

    private int a(int v) {
    }

    public static PoiResult createPagedResult(Query poiSearch$Query0, SearchBound poiSearch$SearchBound0, List list0, List list1, int v, int v1, ArrayList arrayList0) {
        return new PoiResult(poiSearch$Query0, poiSearch$SearchBound0, list0, list1, v, v1, arrayList0);
    }

    public SearchBound getBound() {
    }

    public int getPageCount() {
    }

    public ArrayList getPois() {
        return this.b;
    }

    public Query getQuery() {
        return this.c;
    }

    public List getSearchSuggestionCitys() {
    }

    public List getSearchSuggestionKeywords() {
    }
}

