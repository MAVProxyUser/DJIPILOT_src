package com.amazonaws.services.kms.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.kms.model.GenerateDataKeyWithoutPlaintextRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.util.Map.Entry;

public class GenerateDataKeyWithoutPlaintextRequestMarshaller implements Marshaller {
    public Request marshall(GenerateDataKeyWithoutPlaintextRequest generateDataKeyWithoutPlaintextRequest0) {
        if(generateDataKeyWithoutPlaintextRequest0 != null) {
            Request request0 = new DefaultRequest(generateDataKeyWithoutPlaintextRequest0, "AWSKMS");
            request0.addHeader("X-Amz-Target", "TrentService.GenerateDataKeyWithoutPlaintext");
            request0.setHttpMethod(HttpMethodName.POST);
            request0.setResourcePath("/");
            try {
                StringWriter stringWriter0 = new StringWriter();
                AwsJsonWriter awsJsonWriter0 = JsonUtils.getJsonWriter(stringWriter0);
                awsJsonWriter0.beginObject();
                if(generateDataKeyWithoutPlaintextRequest0.getKeyId() != null) {
                    awsJsonWriter0.name("KeyId");
                    awsJsonWriter0.value(generateDataKeyWithoutPlaintextRequest0.getKeyId());
                }
                if(generateDataKeyWithoutPlaintextRequest0.getEncryptionContext() != null) {
                    awsJsonWriter0.name("EncryptionContext");
                    awsJsonWriter0.beginObject();
                    for(Object object0: generateDataKeyWithoutPlaintextRequest0.getEncryptionContext().entrySet()) {
                        Map.Entry map$Entry0 = (Map.Entry)object0;
                        String s = (String)map$Entry0.getValue();
                        if(s == null) {
                            continue;
                        }
                        awsJsonWriter0.name(((String)map$Entry0.getKey()));
                        awsJsonWriter0.value(s);
                    }
                    awsJsonWriter0.endObject();
                }
                if(generateDataKeyWithoutPlaintextRequest0.getKeySpec() != null) {
                    awsJsonWriter0.name("KeySpec");
                    awsJsonWriter0.value(generateDataKeyWithoutPlaintextRequest0.getKeySpec());
                }
                if(generateDataKeyWithoutPlaintextRequest0.getNumberOfBytes() != null) {
                    awsJsonWriter0.name("NumberOfBytes");
                    awsJsonWriter0.value(generateDataKeyWithoutPlaintextRequest0.getNumberOfBytes());
                }
                if(generateDataKeyWithoutPlaintextRequest0.getGrantTokens() != null) {
                    awsJsonWriter0.name("GrantTokens");
                    awsJsonWriter0.beginArray();
                    for(Object object1: generateDataKeyWithoutPlaintextRequest0.getGrantTokens()) {
                        String s1 = (String)object1;
                        if(s1 == null) {
                            continue;
                        }
                        awsJsonWriter0.value(s1);
                    }
                    awsJsonWriter0.endArray();
                }
                awsJsonWriter0.endObject();
                awsJsonWriter0.close();
                String s2 = stringWriter0.toString();
                request0.setContent(new StringInputStream(s2));
                request0.addHeader("Content-Length", Integer.toString(s2.getBytes(StringUtils.UTF8).length));
            }
            catch(Throwable throwable0) {
                throw new AmazonClientException("Unable to marshall request to JSON: " + throwable0.getMessage(), throwable0);
            }
            if(!request0.getHeaders().containsKey("Content-Type")) {
                request0.addHeader("Content-Type", "application/x-amz-json-1.1");
            }
            return request0;
        }
        throw new AmazonClientException("Invalid argument passed to marshall(GenerateDataKeyWithoutPlaintextRequest)");
    }

    @Override  // com.amazonaws.transform.Marshaller
    public Object marshall(Object object0) throws Exception {
    }
}

