package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.services.cognitoidentity.model.GetIdentityPoolRolesResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

public class GetIdentityPoolRolesResultJsonUnmarshaller implements Unmarshaller {
    private static GetIdentityPoolRolesResultJsonUnmarshaller instance;

    public static GetIdentityPoolRolesResultJsonUnmarshaller getInstance() {
        if(GetIdentityPoolRolesResultJsonUnmarshaller.instance == null) {
            GetIdentityPoolRolesResultJsonUnmarshaller.instance = new GetIdentityPoolRolesResultJsonUnmarshaller();
        }
        return GetIdentityPoolRolesResultJsonUnmarshaller.instance;
    }

    public GetIdentityPoolRolesResult unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
    }
}

