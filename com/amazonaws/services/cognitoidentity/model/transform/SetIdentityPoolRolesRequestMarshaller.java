package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentity.model.RoleMapping;
import com.amazonaws.services.cognitoidentity.model.SetIdentityPoolRolesRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;
import java.util.Map.Entry;

public class SetIdentityPoolRolesRequestMarshaller implements Marshaller {
    public Request marshall(SetIdentityPoolRolesRequest setIdentityPoolRolesRequest0) {
        if(setIdentityPoolRolesRequest0 != null) {
            Request request0 = new DefaultRequest(setIdentityPoolRolesRequest0, "AmazonCognitoIdentity");
            request0.addHeader("X-Amz-Target", "AWSCognitoIdentityService.SetIdentityPoolRoles");
            request0.setHttpMethod(HttpMethodName.POST);
            request0.setResourcePath("/");
            try {
                StringWriter stringWriter0 = new StringWriter();
                AwsJsonWriter awsJsonWriter0 = JsonUtils.getJsonWriter(stringWriter0);
                awsJsonWriter0.beginObject();
                if(setIdentityPoolRolesRequest0.getIdentityPoolId() != null) {
                    awsJsonWriter0.name("IdentityPoolId");
                    awsJsonWriter0.value(setIdentityPoolRolesRequest0.getIdentityPoolId());
                }
                if(setIdentityPoolRolesRequest0.getRoles() != null) {
                    awsJsonWriter0.name("Roles");
                    awsJsonWriter0.beginObject();
                    for(Object object0: setIdentityPoolRolesRequest0.getRoles().entrySet()) {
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
                if(setIdentityPoolRolesRequest0.getRoleMappings() != null) {
                    awsJsonWriter0.name("RoleMappings");
                    awsJsonWriter0.beginObject();
                    for(Object object1: setIdentityPoolRolesRequest0.getRoleMappings().entrySet()) {
                        Map.Entry map$Entry1 = (Map.Entry)object1;
                        RoleMapping roleMapping0 = (RoleMapping)map$Entry1.getValue();
                        if(roleMapping0 == null) {
                            continue;
                        }
                        awsJsonWriter0.name(((String)map$Entry1.getKey()));
                        RoleMappingJsonMarshaller.getInstance().marshall(roleMapping0, awsJsonWriter0);
                    }
                    awsJsonWriter0.endObject();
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
        throw new AmazonClientException("Invalid argument passed to marshall(SetIdentityPoolRolesRequest)");
    }

    @Override  // com.amazonaws.transform.Marshaller
    public Object marshall(Object object0) throws Exception {
        return this.marshall(((SetIdentityPoolRolesRequest)object0));
    }
}

