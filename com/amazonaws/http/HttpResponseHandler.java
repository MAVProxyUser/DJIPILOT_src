package com.amazonaws.http;

public interface HttpResponseHandler {
    Object handle(HttpResponse arg1) throws Exception;

    boolean needsConnectionLeftOpen();
}

