package com.amazonaws.transform;

import com.amazonaws.AmazonServiceException;

public abstract class AbstractErrorUnmarshaller implements Unmarshaller {
    protected final Class exceptionClass;

    public AbstractErrorUnmarshaller() {
    }

    public AbstractErrorUnmarshaller(Class class0) {
    }

    protected AmazonServiceException newException(String s) throws Exception {
    }
}

