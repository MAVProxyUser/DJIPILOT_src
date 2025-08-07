package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.services.securitytoken.model.DecodeAuthorizationMessageRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringUtils;

public class DecodeAuthorizationMessageRequestMarshaller implements Marshaller {
    public Request marshall(DecodeAuthorizationMessageRequest decodeAuthorizationMessageRequest0) {
        if(decodeAuthorizationMessageRequest0 != null) {
            Request request0 = new DefaultRequest(decodeAuthorizationMessageRequest0, "AWSSecurityTokenService");
            request0.addParameter("Action", "DecodeAuthorizationMessage");
            request0.addParameter("Version", "2011-06-15");
            if(decodeAuthorizationMessageRequest0.getEncodedMessage() != null) {
                request0.addParameter("EncodedMessage", StringUtils.fromString(decodeAuthorizationMessageRequest0.getEncodedMessage()));
            }
            return request0;
        }
        throw new AmazonClientException("Invalid argument passed to marshall(DecodeAuthorizationMessageRequest)");
    }

    @Override  // com.amazonaws.transform.Marshaller
    public Object marshall(Object object0) throws Exception {
    }
}

