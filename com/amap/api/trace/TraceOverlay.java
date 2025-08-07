package com.amap.api.trace;

import com.amap.api.maps.AMap;
import com.amap.api.maps.model.Polyline;
import com.amap.api.maps.model.PolylineOptions;
import java.util.ArrayList;
import java.util.List;

public class TraceOverlay {
    public static final int TRACE_STATUS_FAILURE;
    public static final int TRACE_STATUS_FINISH;
    public static final int TRACE_STATUS_PREPARE;
    public static final int TRACE_STATUS_PROCESSING;
    private Polyline a;
    private PolylineOptions b;
    private AMap c;
    private List d;
    private int e;
    private int f;
    private int g;

    public TraceOverlay(AMap aMap0) {
    }

    public TraceOverlay(AMap aMap0, List list0) {
        this.d = new ArrayList();
        this.e = 4;
        this.c = aMap0;
        this.a();
        this.d = list0;
        this.b.addAll(list0);
        this.a = aMap0.addPolyline(this.b);
    }

    private PolylineOptions a() {
    }

    public void add(List list0) {
        if(list0 != null && list0.size() != 0) {
            this.d.addAll(list0);
            this.a();
            if(this.a == null) {
                this.a = this.c.addPolyline(this.b);
            }
            Polyline polyline0 = this.a;
            if(polyline0 != null) {
                polyline0.setPoints(this.d);
            }
        }
    }

    public int getDistance() {
    }

    public int getTraceStatus() {
        return this.e;
    }

    public int getWaitTime() {
        return this.g;
    }

    public void remove() {
    }

    public void setDistance(int v) {
    }

    public void setProperCamera(List list0) {
    }

    public void setTraceStatus(int v) {
    }

    public void setWaitTime(int v) {
    }

    public void zoopToSpan() {
        this.setProperCamera(this.b.getPoints());
    }
}

