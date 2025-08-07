package com.amazonaws.handlers;

import com.amazonaws.Request;
import com.amazonaws.Response;

public abstract class RequestHandler2 {
    public static RequestHandler2 adapt(RequestHandler requestHandler0) {
    }

    public abstract void afterError(Request arg1, Response arg2, Exception arg3);

    public abstract void afterResponse(Request arg1, Response arg2);

    public abstract void beforeRequest(Request arg1);
}

