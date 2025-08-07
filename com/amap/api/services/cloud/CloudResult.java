package com.amap.api.services.cloud;

import java.util.ArrayList;

public final class CloudResult {
    private int a;
    private ArrayList b;
    private int c;
    private int d;
    private Query e;
    private SearchBound f;

    private CloudResult(Query cloudSearch$Query0, int v, SearchBound cloudSearch$SearchBound0, int v1, ArrayList arrayList0) {
    }

    private int a(int v) {
    }

    public static CloudResult createPagedResult(Query cloudSearch$Query0, int v, SearchBound cloudSearch$SearchBound0, int v1, ArrayList arrayList0) {
    }

    public SearchBound getBound() {
    }

    public ArrayList getClouds() {
        return this.b;
    }

    public int getPageCount() {
    }

    public Query getQuery() {
        return this.e;
    }

    public int getTotalCount() {
    }
}

