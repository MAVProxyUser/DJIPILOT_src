package com.amap.api.trace;

import java.util.List;

public interface TraceListener {
    void onFinished(int arg1, List arg2, int arg3, int arg4);

    void onRequestFailed(int arg1, String arg2);

    void onTraceProcessing(int arg1, int arg2, List arg3);
}

