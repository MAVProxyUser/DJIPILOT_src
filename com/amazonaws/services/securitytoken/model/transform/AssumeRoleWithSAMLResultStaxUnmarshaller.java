package com.amazonaws.services.securitytoken.model.transform;

import com.amazonaws.services.securitytoken.model.AssumeRoleWithSAMLResult;
import com.amazonaws.transform.SimpleTypeStaxUnmarshallers.IntegerStaxUnmarshaller;
import com.amazonaws.transform.SimpleTypeStaxUnmarshallers.StringStaxUnmarshaller;
import com.amazonaws.transform.StaxUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

public class AssumeRoleWithSAMLResultStaxUnmarshaller implements Unmarshaller {
    private static AssumeRoleWithSAMLResultStaxUnmarshaller instance;

    public static AssumeRoleWithSAMLResultStaxUnmarshaller getInstance() {
    }

    public AssumeRoleWithSAMLResult unmarshall(StaxUnmarshallerContext staxUnmarshallerContext0) throws Exception {
        AssumeRoleWithSAMLResult assumeRoleWithSAMLResult0 = new AssumeRoleWithSAMLResult();
        int v = staxUnmarshallerContext0.getCurrentDepth();
        int v1 = v + 1;
        if(staxUnmarshallerContext0.isStartOfDocument()) {
            v1 += 2;
        }
        do {
            switch(staxUnmarshallerContext0.nextEvent()) {
                case 1: {
                    return assumeRoleWithSAMLResult0;
                }
                case 2: {
                    if(staxUnmarshallerContext0.testExpression("Credentials", v1)) {
                        assumeRoleWithSAMLResult0.setCredentials(CredentialsStaxUnmarshaller.getInstance().unmarshall(staxUnmarshallerContext0));
                        break;
                    }
                    if(staxUnmarshallerContext0.testExpression("AssumedRoleUser", v1)) {
                        assumeRoleWithSAMLResult0.setAssumedRoleUser(AssumedRoleUserStaxUnmarshaller.getInstance().unmarshall(staxUnmarshallerContext0));
                        break;
                    }
                    if(staxUnmarshallerContext0.testExpression("PackedPolicySize", v1)) {
                        assumeRoleWithSAMLResult0.setPackedPolicySize(IntegerStaxUnmarshaller.getInstance().unmarshall(staxUnmarshallerContext0));
                        break;
                    }
                    if(staxUnmarshallerContext0.testExpression("Subject", v1)) {
                        assumeRoleWithSAMLResult0.setSubject(StringStaxUnmarshaller.getInstance().unmarshall(staxUnmarshallerContext0));
                        break;
                    }
                    if(staxUnmarshallerContext0.testExpression("SubjectType", v1)) {
                        assumeRoleWithSAMLResult0.setSubjectType(StringStaxUnmarshaller.getInstance().unmarshall(staxUnmarshallerContext0));
                        break;
                    }
                    if(staxUnmarshallerContext0.testExpression("Issuer", v1)) {
                        assumeRoleWithSAMLResult0.setIssuer(StringStaxUnmarshaller.getInstance().unmarshall(staxUnmarshallerContext0));
                        break;
                    }
                    if(staxUnmarshallerContext0.testExpression("Audience", v1)) {
                        assumeRoleWithSAMLResult0.setAudience(StringStaxUnmarshaller.getInstance().unmarshall(staxUnmarshallerContext0));
                        break;
                    }
                    if(!staxUnmarshallerContext0.testExpression("NameQualifier", v1)) {
                        break;
                    }
                    assumeRoleWithSAMLResult0.setNameQualifier(StringStaxUnmarshaller.getInstance().unmarshall(staxUnmarshallerContext0));
                    break;
                }
                case 3: {
                    if(staxUnmarshallerContext0.getCurrentDepth() >= v) {
                        break;
                    }
                    return assumeRoleWithSAMLResult0;
                }
            }
        }
        while(true);
        return assumeRoleWithSAMLResult0;
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
    }
}

