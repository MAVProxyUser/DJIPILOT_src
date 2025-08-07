package com.amazonaws.services.kms.model.transform;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.http.JsonErrorResponseHandler.JsonErrorResponse;
import com.amazonaws.services.kms.model.UnsupportedOperationException;
import com.amazonaws.transform.JsonErrorUnmarshaller;

public class UnsupportedOperationExceptionUnmarshaller extends JsonErrorUnmarshaller {
    @Override  // com.amazonaws.transform.JsonErrorUnmarshaller
    public boolean match(JsonErrorResponse jsonErrorResponseHandler$JsonErrorResponse0) throws Exception {
        return jsonErrorResponseHandler$JsonErrorResponse0.getErrorCode().equals("UnsupportedOperationException");
    }

    @Override  // com.amazonaws.transform.JsonErrorUnmarshaller
    public AmazonServiceException unmarshall(JsonErrorResponse jsonErrorResponseHandler$JsonErrorResponse0) throws Exception {
        AmazonServiceException amazonServiceException0 = (UnsupportedOperationException)super.unmarshall(jsonErrorResponseHandler$JsonErrorResponse0);
        ((UnsupportedOperationException)amazonServiceException0).setErrorCode("UnsupportedOperationException");
        return amazonServiceException0;
    }

    @Override  // com.amazonaws.transform.JsonErrorUnmarshaller
    public Object unmarshall(Object object0) throws Exception {
    }
}

