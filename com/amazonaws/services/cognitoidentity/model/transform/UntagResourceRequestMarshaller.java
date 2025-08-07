package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentity.model.UntagResourceRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;

public class UntagResourceRequestMarshaller implements Marshaller {
    public Request marshall(UntagResourceRequest untagResourceRequest0) {
        if(untagResourceRequest0 != null) {
            Request request0 = new DefaultRequest(untagResourceRequest0, "AmazonCognitoIdentity");
            request0.addHeader("X-Amz-Target", "AWSCognitoIdentityService.UntagResource");
            request0.setHttpMethod(HttpMethodName.POST);
            request0.setResourcePath("/");
            try {
                StringWriter stringWriter0 = new StringWriter();
                AwsJsonWriter awsJsonWriter0 = JsonUtils.getJsonWriter(stringWriter0);
                awsJsonWriter0.beginObject();
                if(untagResourceRequest0.getResourceArn() != null) {
                    awsJsonWriter0.name("ResourceArn");
                    awsJsonWriter0.value(untagResourceRequest0.getResourceArn());
                }
                if(untagResourceRequest0.getTagKeys() != null) {
                    awsJsonWriter0.name("TagKeys");
                    awsJsonWriter0.beginArray();
                    for(Object object0: untagResourceRequest0.getTagKeys()) {
                        String s = (String)object0;
                        if(s == null) {
                            continue;
                        }
                        awsJsonWriter0.value(s);
                    }
                    awsJsonWriter0.endArray();
                }
                awsJsonWriter0.endObject();
                awsJsonWriter0.close();
                String s1 = stringWriter0.toString();
                request0.setContent(new StringInputStream(s1));
                request0.addHeader("Content-Length", Integer.toString(s1.getBytes(StringUtils.UTF8).length));
            }
            catch(Throwable throwable0) {
                throw new AmazonClientException("Unable to marshall request to JSON: " + throwable0.getMessage(), throwable0);
            }
            if(!request0.getHeaders().containsKey("Content-Type")) {
                request0.addHeader("Content-Type", "application/x-amz-json-1.1");
            }
            return request0;
        }
        throw new AmazonClientException("Invalid argument passed to marshall(UntagResourceRequest)");
    }

    @Override  // com.amazonaws.transform.Marshaller
    public Object marshall(Object object0) throws Exception {
    }
}

