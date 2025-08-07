package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.services.cognitoidentity.model.UnprocessedIdentityId;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

class UnprocessedIdentityIdJsonUnmarshaller implements Unmarshaller {
    private static UnprocessedIdentityIdJsonUnmarshaller instance;

    public static UnprocessedIdentityIdJsonUnmarshaller getInstance() {
        if(UnprocessedIdentityIdJsonUnmarshaller.instance == null) {
            UnprocessedIdentityIdJsonUnmarshaller.instance = new UnprocessedIdentityIdJsonUnmarshaller();
        }
        return UnprocessedIdentityIdJsonUnmarshaller.instance;
    }

    public UnprocessedIdentityId unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
        return this.unmarshall(((JsonUnmarshallerContext)object0));
    }
}

