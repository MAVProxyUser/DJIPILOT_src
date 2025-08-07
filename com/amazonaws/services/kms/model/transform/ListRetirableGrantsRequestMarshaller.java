package com.amazonaws.services.kms.model.transform;

import com.amazonaws.AmazonClientException;
import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.http.HttpMethodName;
import com.amazonaws.services.kms.model.ListRetirableGrantsRequest;
import com.amazonaws.transform.Marshaller;
import com.amazonaws.util.StringInputStream;
import com.amazonaws.util.StringUtils;
import com.amazonaws.util.json.AwsJsonWriter;
import com.amazonaws.util.json.JsonUtils;
import java.io.StringWriter;

public class ListRetirableGrantsRequestMarshaller implements Marshaller {
    public Request marshall(ListRetirableGrantsRequest listRetirableGrantsRequest0) {
        if(listRetirableGrantsRequest0 != null) {
            Request request0 = new DefaultRequest(listRetirableGrantsRequest0, "AWSKMS");
            request0.addHeader("X-Amz-Target", "TrentService.ListRetirableGrants");
            request0.setHttpMethod(HttpMethodName.POST);
            request0.setResourcePath("/");
            try {
                StringWriter stringWriter0 = new StringWriter();
                AwsJsonWriter awsJsonWriter0 = JsonUtils.getJsonWriter(stringWriter0);
                awsJsonWriter0.beginObject();
                if(listRetirableGrantsRequest0.getLimit() != null) {
                    awsJsonWriter0.name("Limit");
                    awsJsonWriter0.value(listRetirableGrantsRequest0.getLimit());
                }
                if(listRetirableGrantsRequest0.getMarker() != null) {
                    awsJsonWriter0.name("Marker");
                    awsJsonWriter0.value(listRetirableGrantsRequest0.getMarker());
                }
                if(listRetirableGrantsRequest0.getRetiringPrincipal() != null) {
                    awsJsonWriter0.name("RetiringPrincipal");
                    awsJsonWriter0.value(listRetirableGrantsRequest0.getRetiringPrincipal());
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
        throw new AmazonClientException("Invalid argument passed to marshall(ListRetirableGrantsRequest)");
    }

    @Override  // com.amazonaws.transform.Marshaller
    public Object marshall(Object object0) throws Exception {
        return this.marshall(((ListRetirableGrantsRequest)object0));
    }
}

