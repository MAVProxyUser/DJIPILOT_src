package com.amazonaws.transform;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.http.JsonErrorResponseHandler.JsonErrorResponse;

public class JsonErrorUnmarshaller extends AbstractErrorUnmarshaller {
    public JsonErrorUnmarshaller() {
    }

    protected JsonErrorUnmarshaller(Class class0) {
    }

    public boolean match(JsonErrorResponse jsonErrorResponseHandler$JsonErrorResponse0) throws Exception {
        return true;
    }

    public AmazonServiceException unmarshall(JsonErrorResponse jsonErrorResponseHandler$JsonErrorResponse0) throws Exception {
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
    }
}

