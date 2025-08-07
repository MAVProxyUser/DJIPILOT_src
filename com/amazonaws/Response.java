package com.amazonaws;

import com.amazonaws.http.HttpResponse;

public final class Response {
    private final HttpResponse httpResponse;
    private final Object response;

    public Response(Object object0, HttpResponse httpResponse0) {
    }

    public Object getAwsResponse() {
        return this.response;
    }

    public HttpResponse getHttpResponse() {
        return this.httpResponse;
    }
}

