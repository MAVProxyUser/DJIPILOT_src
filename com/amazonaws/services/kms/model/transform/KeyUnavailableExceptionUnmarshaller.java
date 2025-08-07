package com.amazonaws.services.kms.model.transform;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.http.JsonErrorResponseHandler.JsonErrorResponse;
import com.amazonaws.services.kms.model.KeyUnavailableException;
import com.amazonaws.transform.JsonErrorUnmarshaller;

public class KeyUnavailableExceptionUnmarshaller extends JsonErrorUnmarshaller {
    @Override  // com.amazonaws.transform.JsonErrorUnmarshaller
    public boolean match(JsonErrorResponse jsonErrorResponseHandler$JsonErrorResponse0) throws Exception {
    }

    @Override  // com.amazonaws.transform.JsonErrorUnmarshaller
    public AmazonServiceException unmarshall(JsonErrorResponse jsonErrorResponseHandler$JsonErrorResponse0) throws Exception {
        AmazonServiceException amazonServiceException0 = (KeyUnavailableException)super.unmarshall(jsonErrorResponseHandler$JsonErrorResponse0);
        ((KeyUnavailableException)amazonServiceException0).setErrorCode("KeyUnavailableException");
        return amazonServiceException0;
    }

    @Override  // com.amazonaws.transform.JsonErrorUnmarshaller
    public Object unmarshall(Object object0) throws Exception {
        return this.unmarshall(((JsonErrorResponse)object0));
    }
}

