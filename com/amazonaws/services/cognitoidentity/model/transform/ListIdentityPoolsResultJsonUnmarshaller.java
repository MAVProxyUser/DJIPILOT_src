package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.services.cognitoidentity.model.ListIdentityPoolsResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;

public class ListIdentityPoolsResultJsonUnmarshaller implements Unmarshaller {
    private static ListIdentityPoolsResultJsonUnmarshaller instance;

    public static ListIdentityPoolsResultJsonUnmarshaller getInstance() {
        if(ListIdentityPoolsResultJsonUnmarshaller.instance == null) {
            ListIdentityPoolsResultJsonUnmarshaller.instance = new ListIdentityPoolsResultJsonUnmarshaller();
        }
        return ListIdentityPoolsResultJsonUnmarshaller.instance;
    }

    public ListIdentityPoolsResult unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
    }
}

