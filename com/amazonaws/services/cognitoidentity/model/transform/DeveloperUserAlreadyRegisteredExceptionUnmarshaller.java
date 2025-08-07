package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.http.JsonErrorResponseHandler.JsonErrorResponse;
import com.amazonaws.services.cognitoidentity.model.DeveloperUserAlreadyRegisteredException;
import com.amazonaws.transform.JsonErrorUnmarshaller;

public class DeveloperUserAlreadyRegisteredExceptionUnmarshaller extends JsonErrorUnmarshaller {
    public DeveloperUserAlreadyRegisteredExceptionUnmarshaller() {
        super(DeveloperUserAlreadyRegisteredException.class);
    }

    @Override  // com.amazonaws.transform.JsonErrorUnmarshaller
    public boolean match(JsonErrorResponse jsonErrorResponseHandler$JsonErrorResponse0) throws Exception {
    }

    @Override  // com.amazonaws.transform.JsonErrorUnmarshaller
    public AmazonServiceException unmarshall(JsonErrorResponse jsonErrorResponseHandler$JsonErrorResponse0) throws Exception {
        AmazonServiceException amazonServiceException0 = (DeveloperUserAlreadyRegisteredException)super.unmarshall(jsonErrorResponseHandler$JsonErrorResponse0);
        ((DeveloperUserAlreadyRegisteredException)amazonServiceException0).setErrorCode("DeveloperUserAlreadyRegisteredException");
        return amazonServiceException0;
    }

    @Override  // com.amazonaws.transform.JsonErrorUnmarshaller
    public Object unmarshall(Object object0) throws Exception {
        return this.unmarshall(((JsonErrorResponse)object0));
    }
}

