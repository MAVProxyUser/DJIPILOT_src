package com.amazonaws.services.kms.model.transform;

import com.amazonaws.services.kms.model.Tag;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

class TagJsonUnmarshaller implements Unmarshaller {
    private static TagJsonUnmarshaller instance;

    public static TagJsonUnmarshaller getInstance() {
    }

    public Tag unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
        AwsJsonReader awsJsonReader0 = jsonUnmarshallerContext0.getReader();
        if(!awsJsonReader0.isContainer()) {
            awsJsonReader0.skipValue();
            return null;
        }
        Tag tag0 = new Tag();
        awsJsonReader0.beginObject();
        while(awsJsonReader0.hasNext()) {
            String s = awsJsonReader0.nextName();
            if(s.equals("TagKey")) {
                tag0.setTagKey(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext0));
                continue;
            }
            if(s.equals("TagValue")) {
                tag0.setTagValue(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext0));
                continue;
            }
            awsJsonReader0.skipValue();
        }
        awsJsonReader0.endObject();
        return tag0;
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
    }
}

