package com.amazonaws.services.cognitoidentity.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.cognitoidentity.model.MergeDeveloperIdentitiesRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;

public class MergeDeveloperIdentitiesRequestMarshaller implements Marshaller {
    public Request marshall(MergeDeveloperIdentitiesRequest mergeDeveloperIdentitiesRequest0) {
        if(mergeDeveloperIdentitiesRequest0 != null) {
            Request request0 = new DefaultRequest(mergeDeveloperIdentitiesRequest0, "AmazonCognitoIdentity");
            request0.addHeader("X-Amz-Target", "AWSCognitoIdentityService.MergeDeveloperIdentities");
            request0.setHttpMethod(HttpMethodName.POST);
            request0.setResourcePath("/");
            try {
                StringWriter stringWriter0 = new StringWriter();
                AwsJsonWriter awsJsonWriter0 = JsonUtils.getJsonWriter(stringWriter0);
                awsJsonWriter0.beginObject();
                if(mergeDeveloperIdentitiesRequest0.getSourceUserIdentifier() != null) {
                    awsJsonWriter0.name("SourceUserIdentifier");
                    awsJsonWriter0.value(mergeDeveloperIdentitiesRequest0.getSourceUserIdentifier());
                }
                if(mergeDeveloperIdentitiesRequest0.getDestinationUserIdentifier() != null) {
                    awsJsonWriter0.name("DestinationUserIdentifier");
                    awsJsonWriter0.value(mergeDeveloperIdentitiesRequest0.getDestinationUserIdentifier());
                }
                if(mergeDeveloperIdentitiesRequest0.getDeveloperProviderName() != null) {
                    awsJsonWriter0.name("DeveloperProviderName");
                    awsJsonWriter0.value(mergeDeveloperIdentitiesRequest0.getDeveloperProviderName());
                }
                if(mergeDeveloperIdentitiesRequest0.getIdentityPoolId() != null) {
                    awsJsonWriter0.name("IdentityPoolId");
                    awsJsonWriter0.value(mergeDeveloperIdentitiesRequest0.getIdentityPoolId());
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
        throw new AmazonClientException("Invalid argument passed to marshall(MergeDeveloperIdentitiesRequest)");
    }

    @Override  // com.amazonaws.transform.Marshaller
    public Object marshall(Object object0) throws Exception {
    }
}

