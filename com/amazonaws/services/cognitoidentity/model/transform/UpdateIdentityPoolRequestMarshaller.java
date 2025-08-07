package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentity.model.CognitoIdentityProvider;
import com.amazonaws.services.cognitoidentity.model.UpdateIdentityPoolRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.util.Map.Entry;

public class UpdateIdentityPoolRequestMarshaller implements Marshaller {
    public Request marshall(UpdateIdentityPoolRequest updateIdentityPoolRequest0) {
        if(updateIdentityPoolRequest0 != null) {
            Request request0 = new DefaultRequest(updateIdentityPoolRequest0, "AmazonCognitoIdentity");
            request0.addHeader("X-Amz-Target", "AWSCognitoIdentityService.UpdateIdentityPool");
            request0.setHttpMethod(HttpMethodName.POST);
            request0.setResourcePath("/");
            try {
                StringWriter stringWriter0 = new StringWriter();
                AwsJsonWriter awsJsonWriter0 = JsonUtils.getJsonWriter(stringWriter0);
                awsJsonWriter0.beginObject();
                if(updateIdentityPoolRequest0.getIdentityPoolId() != null) {
                    awsJsonWriter0.name("IdentityPoolId");
                    awsJsonWriter0.value(updateIdentityPoolRequest0.getIdentityPoolId());
                }
                if(updateIdentityPoolRequest0.getIdentityPoolName() != null) {
                    awsJsonWriter0.name("IdentityPoolName");
                    awsJsonWriter0.value(updateIdentityPoolRequest0.getIdentityPoolName());
                }
                if(updateIdentityPoolRequest0.getAllowUnauthenticatedIdentities() != null) {
                    awsJsonWriter0.name("AllowUnauthenticatedIdentities");
                    awsJsonWriter0.value(updateIdentityPoolRequest0.getAllowUnauthenticatedIdentities().booleanValue());
                }
                if(updateIdentityPoolRequest0.getAllowClassicFlow() != null) {
                    awsJsonWriter0.name("AllowClassicFlow");
                    awsJsonWriter0.value(updateIdentityPoolRequest0.getAllowClassicFlow().booleanValue());
                }
                if(updateIdentityPoolRequest0.getSupportedLoginProviders() != null) {
                    awsJsonWriter0.name("SupportedLoginProviders");
                    awsJsonWriter0.beginObject();
                    for(Object object0: updateIdentityPoolRequest0.getSupportedLoginProviders().entrySet()) {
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
                if(updateIdentityPoolRequest0.getDeveloperProviderName() != null) {
                    awsJsonWriter0.name("DeveloperProviderName");
                    awsJsonWriter0.value(updateIdentityPoolRequest0.getDeveloperProviderName());
                }
                if(updateIdentityPoolRequest0.getOpenIdConnectProviderARNs() != null) {
                    awsJsonWriter0.name("OpenIdConnectProviderARNs");
                    awsJsonWriter0.beginArray();
                    for(Object object1: updateIdentityPoolRequest0.getOpenIdConnectProviderARNs()) {
                        String s1 = (String)object1;
                        if(s1 == null) {
                            continue;
                        }
                        awsJsonWriter0.value(s1);
                    }
                    awsJsonWriter0.endArray();
                }
                if(updateIdentityPoolRequest0.getCognitoIdentityProviders() != null) {
                    awsJsonWriter0.name("CognitoIdentityProviders");
                    awsJsonWriter0.beginArray();
                    for(Object object2: updateIdentityPoolRequest0.getCognitoIdentityProviders()) {
                        CognitoIdentityProvider cognitoIdentityProvider0 = (CognitoIdentityProvider)object2;
                        if(cognitoIdentityProvider0 == null) {
                            continue;
                        }
                        CognitoIdentityProviderJsonMarshaller.getInstance().marshall(cognitoIdentityProvider0, awsJsonWriter0);
                    }
                    awsJsonWriter0.endArray();
                }
                if(updateIdentityPoolRequest0.getSamlProviderARNs() != null) {
                    awsJsonWriter0.name("SamlProviderARNs");
                    awsJsonWriter0.beginArray();
                    for(Object object3: updateIdentityPoolRequest0.getSamlProviderARNs()) {
                        String s2 = (String)object3;
                        if(s2 == null) {
                            continue;
                        }
                        awsJsonWriter0.value(s2);
                    }
                    awsJsonWriter0.endArray();
                }
                if(updateIdentityPoolRequest0.getIdentityPoolTags() != null) {
                    awsJsonWriter0.name("IdentityPoolTags");
                    awsJsonWriter0.beginObject();
                    for(Object object4: updateIdentityPoolRequest0.getIdentityPoolTags().entrySet()) {
                        Map.Entry map$Entry1 = (Map.Entry)object4;
                        String s3 = (String)map$Entry1.getValue();
                        if(s3 == null) {
                            continue;
                        }
                        awsJsonWriter0.name(((String)map$Entry1.getKey()));
                        awsJsonWriter0.value(s3);
                    }
                    awsJsonWriter0.endObject();
                }
                awsJsonWriter0.endObject();
                awsJsonWriter0.close();
                String s4 = stringWriter0.toString();
                request0.setContent(new StringInputStream(s4));
                request0.addHeader("Content-Length", Integer.toString(s4.getBytes(StringUtils.UTF8).length));
            }
            catch(Throwable throwable0) {
                throw new AmazonClientException("Unable to marshall request to JSON: " + throwable0.getMessage(), throwable0);
            }
            if(!request0.getHeaders().containsKey("Content-Type")) {
                request0.addHeader("Content-Type", "application/x-amz-json-1.1");
            }
            return request0;
        }
        throw new AmazonClientException("Invalid argument passed to marshall(UpdateIdentityPoolRequest)");
    }

    @Override  // com.amazonaws.transform.Marshaller
    public Object marshall(Object object0) throws Exception {
    }
}

