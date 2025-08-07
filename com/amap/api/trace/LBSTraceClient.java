package com.amap.api.trace;

import android.content.Context;
import java.util.List;

public class LBSTraceClient {
    public static final String LOCATE_TIMEOUT_ERROR;
    public static final String MIN_GRASP_POINT_ERROR;
    public static final String TRACE_SUCCESS;
    public static final int TYPE_AMAP;
    public static final int TYPE_BAIDU;
    public static final int TYPE_GPS;
    private static LBSTraceBase a;
    private static volatile LBSTraceClient b;

    private LBSTraceClient() {
    }

    public LBSTraceClient(Context context0) {
        LBSTraceClient.a(context0);
    }

    private static void a() {
    }

    private static void a(Context context0) {
    }

    public void destroy() {
    }

    public static LBSTraceClient getInstance(Context context0) {
    }

    public void queryProcessedTrace(int v, List list0, int v1, TraceListener traceListener0) {
    }

    public void startTrace(TraceStatusListener traceStatusListener0) {
    }

    public void stopTrace() {
    }
}

