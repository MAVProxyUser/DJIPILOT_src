package com.amazonaws.services.kms.model.transform;

import com.amazonaws.services.kms.model.GetKeyPolicyResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

public class GetKeyPolicyResultJsonUnmarshaller implements Unmarshaller {
    private static GetKeyPolicyResultJsonUnmarshaller instance;

    public static GetKeyPolicyResultJsonUnmarshaller getInstance() {
    }

    public GetKeyPolicyResult unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
        GetKeyPolicyResult getKeyPolicyResult0 = new GetKeyPolicyResult();
        AwsJsonReader awsJsonReader0 = jsonUnmarshallerContext0.getReader();
        awsJsonReader0.beginObject();
        while(awsJsonReader0.hasNext()) {
            if(awsJsonReader0.nextName().equals("Policy")) {
                getKeyPolicyResult0.setPolicy(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext0));
                continue;
            }
            awsJsonReader0.skipValue();
        }
        awsJsonReader0.endObject();
        return getKeyPolicyResult0;
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
        return this.unmarshall(((JsonUnmarshallerContext)object0));
    }
}

