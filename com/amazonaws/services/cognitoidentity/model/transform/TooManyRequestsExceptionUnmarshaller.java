package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.http.JsonErrorResponseHandler.JsonErrorResponse;
import com.amazonaws.transform.JsonErrorUnmarshaller;

public class TooManyRequestsExceptionUnmarshaller extends JsonErrorUnmarshaller {
    @Override  // com.amazonaws.transform.JsonErrorUnmarshaller
    public boolean match(JsonErrorResponse jsonErrorResponseHandler$JsonErrorResponse0) throws Exception {
        return jsonErrorResponseHandler$JsonErrorResponse0.getErrorCode().equals("TooManyRequestsException");
    }

    @Override  // com.amazonaws.transform.JsonErrorUnmarshaller
    public AmazonServiceException unmarshall(JsonErrorResponse jsonErrorResponseHandler$JsonErrorResponse0) throws Exception {
    }

    @Override  // com.amazonaws.transform.JsonErrorUnmarshaller
    public Object unmarshall(Object object0) throws Exception {
    }
}

