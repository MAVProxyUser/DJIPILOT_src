package com.amazonaws.services.kms.model.transform;

import com.amazonaws.services.kms.model.GetPublicKeyResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

public class GetPublicKeyResultJsonUnmarshaller implements Unmarshaller {
    private static GetPublicKeyResultJsonUnmarshaller instance;

    public static GetPublicKeyResultJsonUnmarshaller getInstance() {
        if(GetPublicKeyResultJsonUnmarshaller.instance == null) {
            GetPublicKeyResultJsonUnmarshaller.instance = new GetPublicKeyResultJsonUnmarshaller();
        }
        return GetPublicKeyResultJsonUnmarshaller.instance;
    }

    public GetPublicKeyResult unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
    }
}

