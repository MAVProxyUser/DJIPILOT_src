package com.amazonaws.services.kms.model.transform;

import com.amazonaws.services.kms.model.SignResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

public class SignResultJsonUnmarshaller implements Unmarshaller {
    private static SignResultJsonUnmarshaller instance;

    public static SignResultJsonUnmarshaller getInstance() {
        if(SignResultJsonUnmarshaller.instance == null) {
            SignResultJsonUnmarshaller.instance = new SignResultJsonUnmarshaller();
        }
        return SignResultJsonUnmarshaller.instance;
    }

    public SignResult unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
    }
}

