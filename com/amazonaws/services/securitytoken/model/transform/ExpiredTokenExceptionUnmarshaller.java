package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.services.securitytoken.model.ExpiredTokenException;
import com.amazonaws.transform.StandardErrorUnmarshaller;
import org.w3c.dom.Node;

public class ExpiredTokenExceptionUnmarshaller extends StandardErrorUnmarshaller {
    @Override  // com.amazonaws.transform.StandardErrorUnmarshaller
    public AmazonServiceException unmarshall(Node node0) throws Exception {
        String s = this.parseErrorCode(node0);
        return s != null && (s.equals("ExpiredTokenException")) ? ((ExpiredTokenException)super.unmarshall(node0)) : null;
    }

    @Override  // com.amazonaws.transform.StandardErrorUnmarshaller
    public Object unmarshall(Object object0) throws Exception {
        return this.unmarshall(((Node)object0));
    }
}

