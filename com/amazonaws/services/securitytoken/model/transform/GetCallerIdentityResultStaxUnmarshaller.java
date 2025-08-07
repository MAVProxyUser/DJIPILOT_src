package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.services.securitytoken.model.GetCallerIdentityResult;
import com.amazonaws.transform.StaxUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

public class GetCallerIdentityResultStaxUnmarshaller implements Unmarshaller {
    private static GetCallerIdentityResultStaxUnmarshaller instance;

    public static GetCallerIdentityResultStaxUnmarshaller getInstance() {
        if(GetCallerIdentityResultStaxUnmarshaller.instance == null) {
            GetCallerIdentityResultStaxUnmarshaller.instance = new GetCallerIdentityResultStaxUnmarshaller();
        }
        return GetCallerIdentityResultStaxUnmarshaller.instance;
    }

    public GetCallerIdentityResult unmarshall(StaxUnmarshallerContext staxUnmarshallerContext0) throws Exception {
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
    }
}

