package com.amap.api.services.a;

import android.content.Context;
import android.os.Handler;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.interfaces.IPoiSearch;
import com.amap.api.services.poisearch.PoiResult;
import com.amap.api.services.poisearch.PoiSearch.OnPoiSearchListener;
import com.amap.api.services.poisearch.PoiSearch.Query;
import com.amap.api.services.poisearch.PoiSearch.SearchBound;
import java.util.HashMap;

public class ay implements IPoiSearch {
    private SearchBound a;
    private Query b;
    private Context c;
    private OnPoiSearchListener d;
    private String e;
    private Query f;
    private SearchBound g;
    private int h;
    private static HashMap i;
    private Handler j;

    public ay(Context context0, Query poiSearch$Query0) {
    }

    static Handler a(ay ay0) {
    }

    private void a(PoiResult poiResult0) {
    }

    private boolean a() {
    }

    protected PoiResult a(int v) {
        if(this.b(v)) {
            return (PoiResult)ay.i.get(Integer.valueOf(v));
        }
        throw new IllegalArgumentException("page out of range");
    }

    static OnPoiSearchListener b(ay ay0) {
    }

    private boolean b() {
    }

    private boolean b(int v) {
    }

    private boolean c() {
    }

    @Override  // com.amap.api.services.interfaces.IPoiSearch
    public SearchBound getBound() {
    }

    @Override  // com.amap.api.services.interfaces.IPoiSearch
    public String getLanguage() {
    }

    @Override  // com.amap.api.services.interfaces.IPoiSearch
    public Query getQuery() {
    }

    @Override  // com.amap.api.services.interfaces.IPoiSearch
    public PoiResult searchPOI() throws AMapException {
    }

    @Override  // com.amap.api.services.interfaces.IPoiSearch
    public void searchPOIAsyn() {

        class com.amap.api.services.a.ay.1 implements Runnable {
            final ay a;

            com.amap.api.services.a.ay.1(ay ay0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.amap.api.services.interfaces.IPoiSearch
    public PoiItem searchPOIId(String s) throws AMapException {
    }

    @Override  // com.amap.api.services.interfaces.IPoiSearch
    public void searchPOIIdAsyn(String s) {

        class com.amap.api.services.a.ay.2 implements Runnable {
            final String a;
            final ay b;

            com.amap.api.services.a.ay.2(String s) {
                ay.this = ay0;
                this.a = s;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.amap.api.services.interfaces.IPoiSearch
    public void setBound(SearchBound poiSearch$SearchBound0) {
    }

    @Override  // com.amap.api.services.interfaces.IPoiSearch
    public void setLanguage(String s) {
    }

    @Override  // com.amap.api.services.interfaces.IPoiSearch
    public void setOnPoiSearchListener(OnPoiSearchListener poiSearch$OnPoiSearchListener0) {
        this.d = poiSearch$OnPoiSearchListener0;
    }

    @Override  // com.amap.api.services.interfaces.IPoiSearch
    public void setQuery(Query poiSearch$Query0) {
    }
}

