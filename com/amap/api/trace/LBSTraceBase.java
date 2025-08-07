package com.amap.api.trace;

import java.util.List;

public interface LBSTraceBase {
    void destroy();

    void queryProcessedTrace(int arg1, List arg2, int arg3, TraceListener arg4);

    void setLocationInterval(long arg1);

    void setTraceStatusInterval(int arg1);

    void startTrace(TraceStatusListener arg1);

    void stopTrace();
}

