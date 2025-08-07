package com.amazonaws.services.kms.model.transform;

import com.amazonaws.services.kms.model.ScheduleKeyDeletionResult;
import com.amazonaws.transform.JsonUnmarshallerContext;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers.DateJsonUnmarshaller;
import com.amazonaws.transform.SimpleTypeJsonUnmarshallers.StringJsonUnmarshaller;
import com.amazonaws.transform.Unmarshaller;
import com.amazonaws.util.json.AwsJsonReader;

public class ScheduleKeyDeletionResultJsonUnmarshaller implements Unmarshaller {
    private static ScheduleKeyDeletionResultJsonUnmarshaller instance;

    public static ScheduleKeyDeletionResultJsonUnmarshaller getInstance() {
    }

    public ScheduleKeyDeletionResult unmarshall(JsonUnmarshallerContext jsonUnmarshallerContext0) throws Exception {
        ScheduleKeyDeletionResult scheduleKeyDeletionResult0 = new ScheduleKeyDeletionResult();
        AwsJsonReader awsJsonReader0 = jsonUnmarshallerContext0.getReader();
        awsJsonReader0.beginObject();
        while(awsJsonReader0.hasNext()) {
            String s = awsJsonReader0.nextName();
            if(s.equals("KeyId")) {
                scheduleKeyDeletionResult0.setKeyId(StringJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext0));
                continue;
            }
            if(s.equals("DeletionDate")) {
                scheduleKeyDeletionResult0.setDeletionDate(DateJsonUnmarshaller.getInstance().unmarshall(jsonUnmarshallerContext0));
                continue;
            }
            awsJsonReader0.skipValue();
        }
        awsJsonReader0.endObject();
        return scheduleKeyDeletionResult0;
    }

    @Override  // com.amazonaws.transform.Unmarshaller
    public Object unmarshall(Object object0) throws Exception {
    }
}

