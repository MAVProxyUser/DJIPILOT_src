package com.amazonaws.services.kms.model.transform;

import com.amazonaws.services.kms.model.DescribeKeyResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

public class DescribeKeyResultJsonUnmarshaller implements Unmarshaller {
    private static DescribeKeyResultJsonUnmarshaller instance;

    public static DescribeKeyResultJsonUnmarshaller getInstance() {
    }

    public DescribeKeyResult unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
        DescribeKeyResult describeKeyResult0 = new DescribeKeyResult();
        AwsJsonReader awsJsonReader0 = jsonUnmarshallerContext0.getReader();
        awsJsonReader0.beginObject();
        while(awsJsonReader0.hasNext()) {
            if(awsJsonReader0.nextName().equals("KeyMetadata")) {
                describeKeyResult0.setKeyMetadata(KeyMetadataJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext0));
                continue;
            }
            awsJsonReader0.skipValue();
        }
        awsJsonReader0.endObject();
        return describeKeyResult0;
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
    }
}

