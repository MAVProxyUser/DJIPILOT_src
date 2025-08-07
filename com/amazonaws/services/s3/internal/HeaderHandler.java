package com.amazonaws.services.s3.internal;

import com.amazonaws.http.HttpResponse;

public interface HeaderHandler {
    void handle(Object arg1, HttpResponse arg2);
}

