package com.amazonaws.services.kms.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.kms.model.CreateAliasRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;

public class CreateAliasRequestMarshaller implements Marshaller {
    public Request marshall(CreateAliasRequest createAliasRequest0) {
        if(createAliasRequest0 != null) {
            Request request0 = new DefaultRequest(createAliasRequest0, "AWSKMS");
            request0.addHeader("X-Amz-Target", "TrentService.CreateAlias");
            request0.setHttpMethod(HttpMethodName.POST);
            request0.setResourcePath("/");
            try {
                StringWriter stringWriter0 = new StringWriter();
                AwsJsonWriter awsJsonWriter0 = JsonUtils.getJsonWriter(stringWriter0);
                awsJsonWriter0.beginObject();
                if(createAliasRequest0.getAliasName() != null) {
                    awsJsonWriter0.name("AliasName");
                    awsJsonWriter0.value(createAliasRequest0.getAliasName());
                }
                if(createAliasRequest0.getTargetKeyId() != null) {
                    awsJsonWriter0.name("TargetKeyId");
                    awsJsonWriter0.value(createAliasRequest0.getTargetKeyId());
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
        throw new AmazonClientException("Invalid argument passed to marshall(CreateAliasRequest)");
    }

    @Override  // com.amazonaws.transform.Marshaller
    public Object marshall(Object object0) throws Exception {
        return this.marshall(((CreateAliasRequest)object0));
    }
}

