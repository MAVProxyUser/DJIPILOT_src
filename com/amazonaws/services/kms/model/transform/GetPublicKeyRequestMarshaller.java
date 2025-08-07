package com.amazonaws.services.kms.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.kms.model.GetPublicKeyRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;

public class GetPublicKeyRequestMarshaller implements Marshaller {
    public Request marshall(GetPublicKeyRequest getPublicKeyRequest0) {
        if(getPublicKeyRequest0 != null) {
            Request request0 = new DefaultRequest(getPublicKeyRequest0, "AWSKMS");
            request0.addHeader("X-Amz-Target", "TrentService.GetPublicKey");
            request0.setHttpMethod(HttpMethodName.POST);
            request0.setResourcePath("/");
            try {
                StringWriter stringWriter0 = new StringWriter();
                AwsJsonWriter awsJsonWriter0 = JsonUtils.getJsonWriter(stringWriter0);
                awsJsonWriter0.beginObject();
                if(getPublicKeyRequest0.getKeyId() != null) {
                    awsJsonWriter0.name("KeyId");
                    awsJsonWriter0.value(getPublicKeyRequest0.getKeyId());
                }
                if(getPublicKeyRequest0.getGrantTokens() != null) {
                    awsJsonWriter0.name("GrantTokens");
                    awsJsonWriter0.beginArray();
                    for(Object object0: getPublicKeyRequest0.getGrantTokens()) {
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
        throw new AmazonClientException("Invalid argument passed to marshall(GetPublicKeyRequest)");
    }

    @Override  // com.amazonaws.transform.Marshaller
    public Object marshall(Object object0) throws Exception {
    }
}

