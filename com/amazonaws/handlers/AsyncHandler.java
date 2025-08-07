package com.amazonaws.handlers;

import com.amazonaws.AmazonWebServiceRequest;

public interface AsyncHandler {
    void onError(Exception arg1);

    void onSuccess(AmazonWebServiceRequest arg1, Object arg2);
}

