package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentity.model.UnlinkDeveloperIdentityRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;

public class UnlinkDeveloperIdentityRequestMarshaller implements Marshaller {
    public Request marshall(UnlinkDeveloperIdentityRequest unlinkDeveloperIdentityRequest0) {
        if(unlinkDeveloperIdentityRequest0 != null) {
            Request request0 = new DefaultRequest(unlinkDeveloperIdentityRequest0, "AmazonCognitoIdentity");
            request0.addHeader("X-Amz-Target", "AWSCognitoIdentityService.UnlinkDeveloperIdentity");
            request0.setHttpMethod(HttpMethodName.POST);
            request0.setResourcePath("/");
            try {
                StringWriter stringWriter0 = new StringWriter();
                AwsJsonWriter awsJsonWriter0 = JsonUtils.getJsonWriter(stringWriter0);
                awsJsonWriter0.beginObject();
                if(unlinkDeveloperIdentityRequest0.getIdentityId() != null) {
                    awsJsonWriter0.name("IdentityId");
                    awsJsonWriter0.value(unlinkDeveloperIdentityRequest0.getIdentityId());
                }
                if(unlinkDeveloperIdentityRequest0.getIdentityPoolId() != null) {
                    awsJsonWriter0.name("IdentityPoolId");
                    awsJsonWriter0.value(unlinkDeveloperIdentityRequest0.getIdentityPoolId());
                }
                if(unlinkDeveloperIdentityRequest0.getDeveloperProviderName() != null) {
                    awsJsonWriter0.name("DeveloperProviderName");
                    awsJsonWriter0.value(unlinkDeveloperIdentityRequest0.getDeveloperProviderName());
                }
                if(unlinkDeveloperIdentityRequest0.getDeveloperUserIdentifier() != null) {
                    awsJsonWriter0.name("DeveloperUserIdentifier");
                    awsJsonWriter0.value(unlinkDeveloperIdentityRequest0.getDeveloperUserIdentifier());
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
        throw new AmazonClientException("Invalid argument passed to marshall(UnlinkDeveloperIdentityRequest)");
    }

    @Override  // com.amazonaws.transform.Marshaller
    public Object marshall(Object object0) throws Exception {
    }
}

