package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.services.cognitoidentity.model.IdentityPoolShortDescription;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

class IdentityPoolShortDescriptionJsonUnmarshaller implements Unmarshaller {
    private static IdentityPoolShortDescriptionJsonUnmarshaller instance;

    public static IdentityPoolShortDescriptionJsonUnmarshaller getInstance() {
    }

    public IdentityPoolShortDescription unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
        AwsJsonReader awsJsonReader0 = jsonUnmarshallerContext0.getReader();
        if(!awsJsonReader0.isContainer()) {
            awsJsonReader0.skipValue();
            return null;
        }
        IdentityPoolShortDescription identityPoolShortDescription0 = new IdentityPoolShortDescription();
        awsJsonReader0.beginObject();
        while(awsJsonReader0.hasNext()) {
            String s = awsJsonReader0.nextName();
            if(s.equals("IdentityPoolId")) {
                identityPoolShortDescription0.setIdentityPoolId(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext0));
                continue;
            }
            if(s.equals("IdentityPoolName")) {
                identityPoolShortDescription0.setIdentityPoolName(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext0));
                continue;
            }
            awsJsonReader0.skipValue();
        }
        awsJsonReader0.endObject();
        return identityPoolShortDescription0;
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
    }
}

