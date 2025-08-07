package com.amazonaws.handlers;

import com.amazonaws.Request;
import com.amazonaws.util.TimingInfo;

public interface RequestHandler {
    void afterError(Request arg1, Exception arg2);

    void afterResponse(Request arg1, Object arg2, TimingInfo arg3);

    void beforeRequest(Request arg1);
}

