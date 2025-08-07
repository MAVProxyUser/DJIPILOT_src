package com.amazonaws.services.kms.model.transform;

import com.amazonaws.services.kms.model.GrantConstraints;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.MapUnmarshaller;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

class GrantConstraintsJsonUnmarshaller implements Unmarshaller {
    private static GrantConstraintsJsonUnmarshaller instance;

    public static GrantConstraintsJsonUnmarshaller getInstance() {
    }

    public GrantConstraints unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
        AwsJsonReader awsJsonReader0 = jsonUnmarshallerContext0.getReader();
        if(!awsJsonReader0.isContainer()) {
            awsJsonReader0.skipValue();
            return null;
        }
        GrantConstraints grantConstraints0 = new GrantConstraints();
        awsJsonReader0.beginObject();
        while(awsJsonReader0.hasNext()) {
            String s = awsJsonReader0.nextName();
            if(s.equals("EncryptionContextSubset")) {
                grantConstraints0.setEncryptionContextSubset(new MapUnmarshaller(StringJsonUnmarshaller.getInstance()).unmarshall(jsonUnmarshallerContext0));
                continue;
            }
            if(s.equals("EncryptionContextEquals")) {
                grantConstraints0.setEncryptionContextEquals(new MapUnmarshaller(StringJsonUnmarshaller.getInstance()).unmarshall(jsonUnmarshallerContext0));
                continue;
            }
            awsJsonReader0.skipValue();
        }
        awsJsonReader0.endObject();
        return grantConstraints0;
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
        return this.unmarshall(((JsonUnmarshallerContext)object0));
    }
}

