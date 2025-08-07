package com.amazonaws.handlers;

import com.amazonaws.Request;
import com.amazonaws.Response;
import com.amazonaws.util.AWSRequestMetrics;
import com.amazonaws.util.TimingInfo;

final class RequestHandler2Adaptor extends RequestHandler2 {
    private final RequestHandler old;

    RequestHandler2Adaptor(RequestHandler requestHandler0) {
    }

    @Override  // com.amazonaws.handlers.RequestHandler2
    public void afterError(Request request0, Response response0, Exception exception0) {
    }

    @Override  // com.amazonaws.handlers.RequestHandler2
    public void afterResponse(Request request0, Response response0) {
        TimingInfo timingInfo0 = null;
        AWSRequestMetrics aWSRequestMetrics0 = request0 == null ? null : request0.getAWSRequestMetrics();
        Object object0 = response0 == null ? null : response0.getAwsResponse();
        if(aWSRequestMetrics0 != null) {
            timingInfo0 = aWSRequestMetrics0.getTimingInfo();
        }
        this.old.afterResponse(request0, object0, timingInfo0);
    }

    @Override  // com.amazonaws.handlers.RequestHandler2
    public void beforeRequest(Request request0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }
}

