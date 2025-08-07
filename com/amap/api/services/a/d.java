package com.amap.api.services.a;

import android.content.Context;
import com.amap.api.services.busline.BusLineQuery.SearchType;
import com.amap.api.services.busline.BusLineQuery;
import com.amap.api.services.core.AMapException;
import java.util.List;

public class d extends b {
    private int i;
    private List j;
    private List k;

    public d(Context context0, Object object0) {
    }

    @Override  // com.amap.api.services.a.a
    protected Object a(String s) throws AMapException {
    }

    @Override  // com.amap.api.services.a.b
    protected String g() {
    }

    @Override  // com.amap.api.services.a.de
    public String i() {
        if((this.a instanceof BusLineQuery)) {
            if(((BusLineQuery)this.a).getCategory() == SearchType.BY_LINE_ID) {
                return "http://restapi.amap.com/v3/bus/lineid?";
            }
            return ((BusLineQuery)this.a).getCategory() == SearchType.BY_LINE_NAME ? "http://restapi.amap.com/v3/bus/linename?" : "http://restapi.amap.com/v3/bus/?";
        }
        return "http://restapi.amap.com/v3/bus/stopname?";
    }
}

