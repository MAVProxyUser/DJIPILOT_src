package com.amazonaws.services.kms.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.kms.model.ReEncryptRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.util.Map.Entry;

public class ReEncryptRequestMarshaller implements Marshaller {
    public Request marshall(ReEncryptRequest reEncryptRequest0) {
        if(reEncryptRequest0 != null) {
            Request request0 = new DefaultRequest(reEncryptRequest0, "AWSKMS");
            request0.addHeader("X-Amz-Target", "TrentService.ReEncrypt");
            request0.setHttpMethod(HttpMethodName.POST);
            request0.setResourcePath("/");
            try {
                StringWriter stringWriter0 = new StringWriter();
                AwsJsonWriter awsJsonWriter0 = JsonUtils.getJsonWriter(stringWriter0);
                awsJsonWriter0.beginObject();
                if(reEncryptRequest0.getCiphertextBlob() != null) {
                    awsJsonWriter0.name("CiphertextBlob");
                    awsJsonWriter0.value(reEncryptRequest0.getCiphertextBlob());
                }
                if(reEncryptRequest0.getSourceEncryptionContext() != null) {
                    awsJsonWriter0.name("SourceEncryptionContext");
                    awsJsonWriter0.beginObject();
                    for(Object object0: reEncryptRequest0.getSourceEncryptionContext().entrySet()) {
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
                if(reEncryptRequest0.getSourceKeyId() != null) {
                    awsJsonWriter0.name("SourceKeyId");
                    awsJsonWriter0.value(reEncryptRequest0.getSourceKeyId());
                }
                if(reEncryptRequest0.getDestinationKeyId() != null) {
                    awsJsonWriter0.name("DestinationKeyId");
                    awsJsonWriter0.value(reEncryptRequest0.getDestinationKeyId());
                }
                if(reEncryptRequest0.getDestinationEncryptionContext() != null) {
                    awsJsonWriter0.name("DestinationEncryptionContext");
                    awsJsonWriter0.beginObject();
                    for(Object object1: reEncryptRequest0.getDestinationEncryptionContext().entrySet()) {
                        Map.Entry map$Entry1 = (Map.Entry)object1;
                        String s1 = (String)map$Entry1.getValue();
                        if(s1 == null) {
                            continue;
                        }
                        awsJsonWriter0.name(((String)map$Entry1.getKey()));
                        awsJsonWriter0.value(s1);
                    }
                    awsJsonWriter0.endObject();
                }
                if(reEncryptRequest0.getSourceEncryptionAlgorithm() != null) {
                    awsJsonWriter0.name("SourceEncryptionAlgorithm");
                    awsJsonWriter0.value(reEncryptRequest0.getSourceEncryptionAlgorithm());
                }
                if(reEncryptRequest0.getDestinationEncryptionAlgorithm() != null) {
                    awsJsonWriter0.name("DestinationEncryptionAlgorithm");
                    awsJsonWriter0.value(reEncryptRequest0.getDestinationEncryptionAlgorithm());
                }
                if(reEncryptRequest0.getGrantTokens() != null) {
                    awsJsonWriter0.name("GrantTokens");
                    awsJsonWriter0.beginArray();
                    for(Object object2: reEncryptRequest0.getGrantTokens()) {
                        String s2 = (String)object2;
                        if(s2 == null) {
                            continue;
                        }
                        awsJsonWriter0.value(s2);
                    }
                    awsJsonWriter0.endArray();
                }
                awsJsonWriter0.endObject();
                awsJsonWriter0.close();
                String s3 = stringWriter0.toString();
                request0.setContent(new StringInputStream(s3));
                request0.addHeader("Content-Length", Integer.toString(s3.getBytes(StringUtils.UTF8).length));
            }
            catch(Throwable throwable0) {
                throw new AmazonClientException("Unable to marshall request to JSON: " + throwable0.getMessage(), throwable0);
            }
            if(!request0.getHeaders().containsKey("Content-Type")) {
                request0.addHeader("Content-Type", "application/x-amz-json-1.1");
            }
            return request0;
        }
        throw new AmazonClientException("Invalid argument passed to marshall(ReEncryptRequest)");
    }

    @Override  // com.amazonaws.transform.Marshaller
    public Object marshall(Object object0) throws Exception {
    }
}

