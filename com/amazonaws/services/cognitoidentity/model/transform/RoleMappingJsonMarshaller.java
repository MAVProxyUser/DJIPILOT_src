package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.services.cognitoidentity.model.RoleMapping;
import com.amazonaws.util.json.AwsJsonWriter;

class RoleMappingJsonMarshaller {
    private static RoleMappingJsonMarshaller instance;

    public static RoleMappingJsonMarshaller getInstance() {
        if(RoleMappingJsonMarshaller.instance == null) {
            RoleMappingJsonMarshaller.instance = new RoleMappingJsonMarshaller();
        }
        return RoleMappingJsonMarshaller.instance;
    }

    public void marshall(RoleMapping roleMapping0, AwsJsonWriter awsJsonWriter0) throws Exception {
    }
}

