package com.amazonaws.services.kms.model.transform;

import com.amazonaws.services.kms.model.KeyMetadata;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

class KeyMetadataJsonUnmarshaller implements Unmarshaller {
    private static KeyMetadataJsonUnmarshaller instance;

    public static KeyMetadataJsonUnmarshaller getInstance() {
        if(KeyMetadataJsonUnmarshaller.instance == null) {
            KeyMetadataJsonUnmarshaller.instance = new KeyMetadataJsonUnmarshaller();
        }
        return KeyMetadataJsonUnmarshaller.instance;
    }

    public KeyMetadata unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
        return this.unmarshall(((JsonUnmarshallerContext)object0));
    }
}

