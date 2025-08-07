package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.services.securitytoken.model.GetSessionTokenResult;
import com.amazonaws.transform.StaxUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

public class GetSessionTokenResultStaxUnmarshaller implements Unmarshaller {
    private static GetSessionTokenResultStaxUnmarshaller instance;

    public static GetSessionTokenResultStaxUnmarshaller getInstance() {
        if(GetSessionTokenResultStaxUnmarshaller.instance == null) {
            GetSessionTokenResultStaxUnmarshaller.instance = new GetSessionTokenResultStaxUnmarshaller();
        }
        return GetSessionTokenResultStaxUnmarshaller.instance;
    }

    public GetSessionTokenResult unmarshall(StaxUnmarshallerContext staxUnmarshallerContext0) throws Exception {
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
    }
}

