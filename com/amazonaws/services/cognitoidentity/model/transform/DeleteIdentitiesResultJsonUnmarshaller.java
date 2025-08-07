package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.services.cognitoidentity.model.DeleteIdentitiesResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

public class DeleteIdentitiesResultJsonUnmarshaller implements Unmarshaller {
    private static DeleteIdentitiesResultJsonUnmarshaller instance;

    public static DeleteIdentitiesResultJsonUnmarshaller getInstance() {
        if(DeleteIdentitiesResultJsonUnmarshaller.instance == null) {
            DeleteIdentitiesResultJsonUnmarshaller.instance = new DeleteIdentitiesResultJsonUnmarshaller();
        }
        return DeleteIdentitiesResultJsonUnmarshaller.instance;
    }

    public DeleteIdentitiesResult unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
    }
}

