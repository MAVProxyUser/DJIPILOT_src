package com.amazonaws.services.kms.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.kms.model.DecryptRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.util.Map.Entry;

public class DecryptRequestMarshaller implements Marshaller {
    public Request marshall(DecryptRequest decryptRequest0) {
        if(decryptRequest0 != null) {
            Request request0 = new DefaultRequest(decryptRequest0, "AWSKMS");
            request0.addHeader("X-Amz-Target", "TrentService.Decrypt");
            request0.setHttpMethod(HttpMethodName.POST);
            request0.setResourcePath("/");
            try {
                StringWriter stringWriter0 = new StringWriter();
                AwsJsonWriter awsJsonWriter0 = JsonUtils.getJsonWriter(stringWriter0);
                awsJsonWriter0.beginObject();
                if(decryptRequest0.getCiphertextBlob() != null) {
                    awsJsonWriter0.name("CiphertextBlob");
                    awsJsonWriter0.value(decryptRequest0.getCiphertextBlob());
                }
                if(decryptRequest0.getEncryptionContext() != null) {
                    awsJsonWriter0.name("EncryptionContext");
                    awsJsonWriter0.beginObject();
                    for(Object object0: decryptRequest0.getEncryptionContext().entrySet()) {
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
                if(decryptRequest0.getGrantTokens() != null) {
                    awsJsonWriter0.name("GrantTokens");
                    awsJsonWriter0.beginArray();
                    for(Object object1: decryptRequest0.getGrantTokens()) {
                        String s1 = (String)object1;
                        if(s1 == null) {
                            continue;
                        }
                        awsJsonWriter0.value(s1);
                    }
                    awsJsonWriter0.endArray();
                }
                if(decryptRequest0.getKeyId() != null) {
                    awsJsonWriter0.name("KeyId");
                    awsJsonWriter0.value(decryptRequest0.getKeyId());
                }
                if(decryptRequest0.getEncryptionAlgorithm() != null) {
                    awsJsonWriter0.name("EncryptionAlgorithm");
                    awsJsonWriter0.value(decryptRequest0.getEncryptionAlgorithm());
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
        throw new AmazonClientException("Invalid argument passed to marshall(DecryptRequest)");
    }

    @Override  // com.amazonaws.transform.Marshaller
    public Object marshall(Object object0) throws Exception {
        return this.marshall(((DecryptRequest)object0));
    }
}

