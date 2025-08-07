package com.amazonaws.services.kms.model.transform;

import com.amazonaws.services.kms.model.GenerateDataKeyWithoutPlaintextResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

public class GenerateDataKeyWithoutPlaintextResultJsonUnmarshaller implements Unmarshaller {
    private static GenerateDataKeyWithoutPlaintextResultJsonUnmarshaller instance;

    public static GenerateDataKeyWithoutPlaintextResultJsonUnmarshaller getInstance() {
        if(GenerateDataKeyWithoutPlaintextResultJsonUnmarshaller.instance == null) {
            GenerateDataKeyWithoutPlaintextResultJsonUnmarshaller.instance = new GenerateDataKeyWithoutPlaintextResultJsonUnmarshaller();
        }
        return GenerateDataKeyWithoutPlaintextResultJsonUnmarshaller.instance;
    }

    public GenerateDataKeyWithoutPlaintextResult unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
    }
}

