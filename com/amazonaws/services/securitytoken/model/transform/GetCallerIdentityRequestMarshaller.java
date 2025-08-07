package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.services.securitytoken.model.GetCallerIdentityRequest;
import com.amazonaws.transform.Marshaller;

public class GetCallerIdentityRequestMarshaller implements Marshaller {
    public Request marshall(GetCallerIdentityRequest getCallerIdentityRequest0) {
        if(getCallerIdentityRequest0 != null) {
            Request request0 = new DefaultRequest(getCallerIdentityRequest0, "AWSSecurityTokenService");
            request0.addParameter("Action", "GetCallerIdentity");
            request0.addParameter("Version", "2011-06-15");
            return request0;
        }
        throw new AmazonClientException("Invalid argument passed to marshall(GetCallerIdentityRequest)");
    }

    @Override  // com.amazonaws.transform.Marshaller
    public Object marshall(Object object0) throws Exception {
    }
}

