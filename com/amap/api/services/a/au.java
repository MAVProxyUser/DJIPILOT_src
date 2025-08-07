package com.amap.api.services.a;

import android.content.Context;
import android.os.Handler;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.district.DistrictResult;
import com.amap.api.services.district.DistrictSearch.OnDistrictSearchListener;
import com.amap.api.services.district.DistrictSearchQuery;
import com.amap.api.services.interfaces.IDistrictSearch;
import java.util.HashMap;

public class au implements IDistrictSearch {
    private Context a;
    private DistrictSearchQuery b;
    private OnDistrictSearchListener c;
    private DistrictSearchQuery d;
    private int e;
    private static HashMap f;
    private Handler g;

    public au(Context context0) {
    }

    static DistrictSearchQuery a(au au0) {
    }

    private void a(DistrictResult districtResult0) {
    }

    private boolean a() {
        return this.b != null;
    }

    protected DistrictResult a(int v) throws AMapException {
    }

    static OnDistrictSearchListener b(au au0) {
    }

    private boolean b(int v) {
    }

    static Handler c(au au0) {
        return au0.g;
    }

    @Override  // com.amap.api.services.interfaces.IDistrictSearch
    public DistrictSearchQuery getQuery() {
    }

    @Override  // com.amap.api.services.interfaces.IDistrictSearch
    public DistrictResult searchDistrict() throws AMapException {
    }

    @Override  // com.amap.api.services.interfaces.IDistrictSearch
    public void searchDistrictAnsy() {
    }

    @Override  // com.amap.api.services.interfaces.IDistrictSearch
    public void searchDistrictAsyn() {

        class com.amap.api.services.a.au.1 implements Runnable {
            final au a;

            com.amap.api.services.a.au.1(au au0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.amap.api.services.interfaces.IDistrictSearch
    public void setOnDistrictSearchListener(OnDistrictSearchListener districtSearch$OnDistrictSearchListener0) {
    }

    @Override  // com.amap.api.services.interfaces.IDistrictSearch
    public void setQuery(DistrictSearchQuery districtSearchQuery0) {
    }
}

