package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.transform.StandardErrorUnmarshaller;
import org.w3c.dom.Node;

public class InvalidIdentityTokenExceptionUnmarshaller extends StandardErrorUnmarshaller {
    @Override  // com.amazonaws.transform.StandardErrorUnmarshaller
    public AmazonServiceException unmarshall(Node node0) throws Exception {
    }

    @Override  // com.amazonaws.transform.StandardErrorUnmarshaller
    public Object unmarshall(Object object0) throws Exception {
        return this.unmarshall(((Node)object0));
    }
}

