package com.amazonaws.handlers;

import com.amazonaws.Request;
import com.amazonaws.util.TimingInfo;

public abstract class AbstractRequestHandler implements RequestHandler {
    @Override  // com.amazonaws.handlers.RequestHandler
    public void afterError(Request request0, Exception exception0) {
    }

    @Override  // com.amazonaws.handlers.RequestHandler
    public void afterResponse(Request request0, Object object0, TimingInfo timingInfo0) {
    }

    @Override  // com.amazonaws.handlers.RequestHandler
    public void beforeRequest(Request request0) {
    }
}

