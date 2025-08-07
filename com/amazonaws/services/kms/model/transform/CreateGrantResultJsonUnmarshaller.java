package com.amazonaws.services.kms.model.transform;

import com.amazonaws.services.kms.model.CreateGrantResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

public class CreateGrantResultJsonUnmarshaller implements Unmarshaller {
    private static CreateGrantResultJsonUnmarshaller instance;

    public static CreateGrantResultJsonUnmarshaller getInstance() {
    }

    public CreateGrantResult unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
        CreateGrantResult createGrantResult0 = new CreateGrantResult();
        AwsJsonReader awsJsonReader0 = jsonUnmarshallerContext0.getReader();
        awsJsonReader0.beginObject();
        while(awsJsonReader0.hasNext()) {
            String s = awsJsonReader0.nextName();
            if(s.equals("GrantToken")) {
                createGrantResult0.setGrantToken(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext0));
                continue;
            }
            if(s.equals("GrantId")) {
                createGrantResult0.setGrantId(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext0));
                continue;
            }
            awsJsonReader0.skipValue();
        }
        awsJsonReader0.endObject();
        return createGrantResult0;
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
    }
}

