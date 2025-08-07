package com.amazonaws.transform;

import com.amazonaws.AmazonServiceException;
import org.w3c.dom.Node;

public class LegacyErrorUnmarshaller implements Unmarshaller {
    private final Class exceptionClass;

    public LegacyErrorUnmarshaller() {
    }

    protected LegacyErrorUnmarshaller(Class class0) {
    }

    public String getErrorPropertyPath(String s) {
    }

    public String parseErrorCode(Node node0) throws Exception {
    }

    public AmazonServiceException unmarshall(Node node0) throws Exception {
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
    }
}

