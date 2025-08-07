package com.amazonaws.transform;

import com.amazonaws.AmazonServiceException.ErrorType;
import com.amazonaws.AmazonServiceException;
import com.amazonaws.util.XpathUtils;
import org.w3c.dom.Node;

public class StandardErrorUnmarshaller extends AbstractErrorUnmarshaller {
    public StandardErrorUnmarshaller() {
    }

    protected StandardErrorUnmarshaller(Class class0) {
    }

    public String getErrorPropertyPath(String s) {
        return "ErrorResponse/Error/" + s;
    }

    public String parseErrorCode(Node node0) throws Exception {
        return XpathUtils.asString("ErrorResponse/Error/Code", node0);
    }

    public AmazonServiceException unmarshall(Node node0) throws Exception {
        String s = this.parseErrorCode(node0);
        String s1 = XpathUtils.asString("ErrorResponse/Error/Type", node0);
        String s2 = XpathUtils.asString("ErrorResponse/RequestId", node0);
        AmazonServiceException amazonServiceException0 = this.newException(XpathUtils.asString("ErrorResponse/Error/Message", node0));
        amazonServiceException0.setErrorCode(s);
        amazonServiceException0.setRequestId(s2);
        if(s1 == null) {
            amazonServiceException0.setErrorType(ErrorType.Unknown);
            return amazonServiceException0;
        }
        if("Receiver".equalsIgnoreCase(s1)) {
            amazonServiceException0.setErrorType(ErrorType.Service);
            return amazonServiceException0;
        }
        if("Sender".equalsIgnoreCase(s1)) {
            amazonServiceException0.setErrorType(ErrorType.Client);
        }
        return amazonServiceException0;
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
    }
}

