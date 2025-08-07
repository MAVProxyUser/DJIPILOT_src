package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.services.securitytoken.model.GetFederationTokenResult;
import com.amazonaws.transform.StaxUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

public class GetFederationTokenResultStaxUnmarshaller implements Unmarshaller {
    private static GetFederationTokenResultStaxUnmarshaller instance;

    public static GetFederationTokenResultStaxUnmarshaller getInstance() {
        if(GetFederationTokenResultStaxUnmarshaller.instance == null) {
            GetFederationTokenResultStaxUnmarshaller.instance = new GetFederationTokenResultStaxUnmarshaller();
        }
        return GetFederationTokenResultStaxUnmarshaller.instance;
    }

    public GetFederationTokenResult unmarshall(StaxUnmarshallerContext staxUnmarshallerContext0) throws Exception {
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
    }
}

