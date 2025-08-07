package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.services.cognitoidentity.model.CreateIdentityPoolResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

public class CreateIdentityPoolResultJsonUnmarshaller implements Unmarshaller {
    private static CreateIdentityPoolResultJsonUnmarshaller instance;

    public static CreateIdentityPoolResultJsonUnmarshaller getInstance() {
        if(CreateIdentityPoolResultJsonUnmarshaller.instance == null) {
            CreateIdentityPoolResultJsonUnmarshaller.instance = new CreateIdentityPoolResultJsonUnmarshaller();
        }
        return CreateIdentityPoolResultJsonUnmarshaller.instance;
    }

    public CreateIdentityPoolResult unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
    }
}

