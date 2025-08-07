package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.services.cognitoidentity.model.MergeDeveloperIdentitiesResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

public class MergeDeveloperIdentitiesResultJsonUnmarshaller implements Unmarshaller {
    private static MergeDeveloperIdentitiesResultJsonUnmarshaller instance;

    public static MergeDeveloperIdentitiesResultJsonUnmarshaller getInstance() {
    }

    public MergeDeveloperIdentitiesResult unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
        MergeDeveloperIdentitiesResult mergeDeveloperIdentitiesResult0 = new MergeDeveloperIdentitiesResult();
        AwsJsonReader awsJsonReader0 = jsonUnmarshallerContext0.getReader();
        awsJsonReader0.beginObject();
        while(awsJsonReader0.hasNext()) {
            if(awsJsonReader0.nextName().equals("IdentityId")) {
                mergeDeveloperIdentitiesResult0.setIdentityId(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext0));
                continue;
            }
            awsJsonReader0.skipValue();
        }
        awsJsonReader0.endObject();
        return mergeDeveloperIdentitiesResult0;
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
    }
}

