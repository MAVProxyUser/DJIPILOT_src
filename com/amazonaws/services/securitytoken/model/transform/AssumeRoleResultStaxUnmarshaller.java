package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.services.securitytoken.model.AssumeRoleResult;
import com.amazonaws.transform.SimpleTypeStaxUnmarshallers.IntegerStaxUnmarshaller;
import com.amazonaws.transform.StaxUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

public class AssumeRoleResultStaxUnmarshaller implements Unmarshaller {
    private static AssumeRoleResultStaxUnmarshaller instance;

    public static AssumeRoleResultStaxUnmarshaller getInstance() {
    }

    public AssumeRoleResult unmarshall(StaxUnmarshallerContext staxUnmarshallerContext0) throws Exception {
        AssumeRoleResult assumeRoleResult0 = new AssumeRoleResult();
        int v = staxUnmarshallerContext0.getCurrentDepth();
        int v1 = v + 1;
        if(staxUnmarshallerContext0.isStartOfDocument()) {
            v1 += 2;
        }
        do {
            switch(staxUnmarshallerContext0.nextEvent()) {
                case 1: {
                    return assumeRoleResult0;
                }
                case 2: {
                    if(staxUnmarshallerContext0.testExpression("Credentials", v1)) {
                        assumeRoleResult0.setCredentials(CredentialsStaxUnmarshaller.getInstance().unmarshall(staxUnmarshallerContext0));
                        break;
                    }
                    if(staxUnmarshallerContext0.testExpression("AssumedRoleUser", v1)) {
                        assumeRoleResult0.setAssumedRoleUser(AssumedRoleUserStaxUnmarshaller.getInstance().unmarshall(staxUnmarshallerContext0));
                        break;
                    }
                    if(!staxUnmarshallerContext0.testExpression("PackedPolicySize", v1)) {
                        break;
                    }
                    assumeRoleResult0.setPackedPolicySize(IntegerStaxUnmarshaller.getInstance().unmarshall(staxUnmarshallerContext0));
                    break;
                }
                case 3: {
                    if(staxUnmarshallerContext0.getCurrentDepth() >= v) {
                        break;
                    }
                    return assumeRoleResult0;
                }
            }
        }
        while(true);
        return assumeRoleResult0;
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
    }
}

