package com.amazonaws.services.kms.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.kms.model.ScheduleKeyDeletionRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;

public class ScheduleKeyDeletionRequestMarshaller implements Marshaller {
    public Request marshall(ScheduleKeyDeletionRequest scheduleKeyDeletionRequest0) {
        if(scheduleKeyDeletionRequest0 != null) {
            Request request0 = new DefaultRequest(scheduleKeyDeletionRequest0, "AWSKMS");
            request0.addHeader("X-Amz-Target", "TrentService.ScheduleKeyDeletion");
            request0.setHttpMethod(HttpMethodName.POST);
            request0.setResourcePath("/");
            try {
                StringWriter stringWriter0 = new StringWriter();
                AwsJsonWriter awsJsonWriter0 = JsonUtils.getJsonWriter(stringWriter0);
                awsJsonWriter0.beginObject();
                if(scheduleKeyDeletionRequest0.getKeyId() != null) {
                    awsJsonWriter0.name("KeyId");
                    awsJsonWriter0.value(scheduleKeyDeletionRequest0.getKeyId());
                }
                if(scheduleKeyDeletionRequest0.getPendingWindowInDays() != null) {
                    awsJsonWriter0.name("PendingWindowInDays");
                    awsJsonWriter0.value(scheduleKeyDeletionRequest0.getPendingWindowInDays());
                }
                awsJsonWriter0.endObject();
                awsJsonWriter0.close();
                String s = stringWriter0.toString();
                request0.setContent(new StringInputStream(s));
                request0.addHeader("Content-Length", Integer.toString(s.getBytes(StringUtils.UTF8).length));
            }
            catch(Throwable throwable0) {
                throw new AmazonClientException("Unable to marshall request to JSON: " + throwable0.getMessage(), throwable0);
            }
            if(!request0.getHeaders().containsKey("Content-Type")) {
                request0.addHeader("Content-Type", "application/x-amz-json-1.1");
            }
            return request0;
        }
        throw new AmazonClientException("Invalid argument passed to marshall(ScheduleKeyDeletionRequest)");
    }

    @Override  // com.amazonaws.transform.Marshaller
    public Object marshall(Object object0) throws Exception {
    }
}

