package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.services.cognitoidentity.model.GetOpenIdTokenResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

public class GetOpenIdTokenResultJsonUnmarshaller implements Unmarshaller {
    private static GetOpenIdTokenResultJsonUnmarshaller instance;

    public static GetOpenIdTokenResultJsonUnmarshaller getInstance() {
        if(GetOpenIdTokenResultJsonUnmarshaller.instance == null) {
            GetOpenIdTokenResultJsonUnmarshaller.instance = new GetOpenIdTokenResultJsonUnmarshaller();
        }
        return GetOpenIdTokenResultJsonUnmarshaller.instance;
    }

    public GetOpenIdTokenResult unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
    }
}

