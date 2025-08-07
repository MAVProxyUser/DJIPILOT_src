package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.services.securitytoken.model.GetAccessKeyInfoResult;
import com.amazonaws.transform.SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller;
import com.amazonaws.transform.StaxUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

public class GetAccessKeyInfoResultStaxUnmarshaller implements Unmarshaller {
    private static GetAccessKeyInfoResultStaxUnmarshaller instance;

    public static GetAccessKeyInfoResultStaxUnmarshaller getInstance() {
    }

    public GetAccessKeyInfoResult unmarshall(StaxUnmarshallerContext staxUnmarshallerContext0) throws Exception {
        GetAccessKeyInfoResult getAccessKeyInfoResult0 = new GetAccessKeyInfoResult();
        int v = staxUnmarshallerContext0.getCurrentDepth();
        int v1 = v + 1;
        if(staxUnmarshallerContext0.isStartOfDocument()) {
            v1 += 2;
        }
        do {
            switch(staxUnmarshallerContext0.nextEvent()) {
                case 1: {
                    return getAccessKeyInfoResult0;
                }
                case 2: {
                    if(!staxUnmarshallerContext0.testExpression("Account", v1)) {
                        break;
                    }
                    getAccessKeyInfoResult0.setAccount(StringStaxUnmarshaller.getInstance().unmarshall(staxUnmarshallerContext0));
                    break;
                }
                case 3: {
                    if(staxUnmarshallerContext0.getCurrentDepth() >= v) {
                        break;
                    }
                    return getAccessKeyInfoResult0;
                }
            }
        }
        while(true);
        return getAccessKeyInfoResult0;
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
    }
}

