package com.amazonaws.services.kms.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.kms.model.DisconnectCustomKeyStoreRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;

public class DisconnectCustomKeyStoreRequestMarshaller implements Marshaller {
    public Request marshall(DisconnectCustomKeyStoreRequest disconnectCustomKeyStoreRequest0) {
        if(disconnectCustomKeyStoreRequest0 != null) {
            Request request0 = new DefaultRequest(disconnectCustomKeyStoreRequest0, "AWSKMS");
            request0.addHeader("X-Amz-Target", "TrentService.DisconnectCustomKeyStore");
            request0.setHttpMethod(HttpMethodName.POST);
            request0.setResourcePath("/");
            try {
                StringWriter stringWriter0 = new StringWriter();
                AwsJsonWriter awsJsonWriter0 = JsonUtils.getJsonWriter(stringWriter0);
                awsJsonWriter0.beginObject();
                if(disconnectCustomKeyStoreRequest0.getCustomKeyStoreId() != null) {
                    awsJsonWriter0.name("CustomKeyStoreId");
                    awsJsonWriter0.value(disconnectCustomKeyStoreRequest0.getCustomKeyStoreId());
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
        throw new AmazonClientException("Invalid argument passed to marshall(DisconnectCustomKeyStoreRequest)");
    }

    @Override  // com.amazonaws.transform.Marshaller
    public Object marshall(Object object0) throws Exception {
        return this.marshall(((DisconnectCustomKeyStoreRequest)object0));
    }
}

