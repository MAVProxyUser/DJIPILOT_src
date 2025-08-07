package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentity.model.GetOpenIdTokenForDeveloperIdentityRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.util.Map.Entry;

public class GetOpenIdTokenForDeveloperIdentityRequestMarshaller implements Marshaller {
    public Request marshall(GetOpenIdTokenForDeveloperIdentityRequest getOpenIdTokenForDeveloperIdentityRequest0) {
        if(getOpenIdTokenForDeveloperIdentityRequest0 != null) {
            Request request0 = new DefaultRequest(getOpenIdTokenForDeveloperIdentityRequest0, "AmazonCognitoIdentity");
            request0.addHeader("X-Amz-Target", "AWSCognitoIdentityService.GetOpenIdTokenForDeveloperIdentity");
            request0.setHttpMethod(HttpMethodName.POST);
            request0.setResourcePath("/");
            try {
                StringWriter stringWriter0 = new StringWriter();
                AwsJsonWriter awsJsonWriter0 = JsonUtils.getJsonWriter(stringWriter0);
                awsJsonWriter0.beginObject();
                if(getOpenIdTokenForDeveloperIdentityRequest0.getIdentityPoolId() != null) {
                    awsJsonWriter0.name("IdentityPoolId");
                    awsJsonWriter0.value(getOpenIdTokenForDeveloperIdentityRequest0.getIdentityPoolId());
                }
                if(getOpenIdTokenForDeveloperIdentityRequest0.getIdentityId() != null) {
                    awsJsonWriter0.name("IdentityId");
                    awsJsonWriter0.value(getOpenIdTokenForDeveloperIdentityRequest0.getIdentityId());
                }
                if(getOpenIdTokenForDeveloperIdentityRequest0.getLogins() != null) {
                    awsJsonWriter0.name("Logins");
                    awsJsonWriter0.beginObject();
                    for(Object object0: getOpenIdTokenForDeveloperIdentityRequest0.getLogins().entrySet()) {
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
                if(getOpenIdTokenForDeveloperIdentityRequest0.getTokenDuration() != null) {
                    awsJsonWriter0.name("TokenDuration");
                    awsJsonWriter0.value(getOpenIdTokenForDeveloperIdentityRequest0.getTokenDuration());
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
        throw new AmazonClientException("Invalid argument passed to marshall(GetOpenIdTokenForDeveloperIdentityRequest)");
    }

    @Override  // com.amazonaws.transform.Marshaller
    public Object marshall(Object object0) throws Exception {
    }
}

