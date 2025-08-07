package com.amazonaws.transform;

import com.amazonaws.util.json.AwsJsonReader;
import com.amazonaws.util.json.AwsJsonToken;
import java.util.HashMap;
import java.util.Map;

public class MapUnmarshaller implements Unmarshaller {
    private final Unmarshaller valueUnmarshaller;

    public MapUnmarshaller(Unmarshaller unmarshaller0) {
        this.valueUnmarshaller = unmarshaller0;
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
    }

    public Map unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
        AwsJsonReader awsJsonReader0 = jsonUnmarshallerContext0.getReader();
        if(awsJsonReader0.peek() == AwsJsonToken.VALUE_NULL) {
            awsJsonReader0.skipValue();
            return null;
        }
        Map map0 = new HashMap();
        awsJsonReader0.beginObject();
        while(awsJsonReader0.hasNext()) {
            map0.put(awsJsonReader0.nextName(), this.valueUnmarshaller.unmarshall(jsonUnmarshallerContext0));
        }
        awsJsonReader0.endObject();
        return map0;
    }
}

