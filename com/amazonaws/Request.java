package com.amazonaws;

import com.amazonaws.http.HttpMethodName;
import com.amazonaws.util.AWSRequestMetrics;
import java.io.InputStream;
import java.net.URI;
import java.util.Map;

public interface Request {
    void addHeader(String arg1, String arg2);

    void addParameter(String arg1, String arg2);

    AWSRequestMetrics getAWSRequestMetrics();

    InputStream getContent();

    URI getEndpoint();

    Map getHeaders();

    HttpMethodName getHttpMethod();

    AmazonWebServiceRequest getOriginalRequest();

    Map getParameters();

    String getResourcePath();

    String getServiceName();

    int getTimeOffset();

    boolean isStreaming();

    void setAWSRequestMetrics(AWSRequestMetrics arg1);

    void setContent(InputStream arg1);

    void setEndpoint(URI arg1);

    void setHeaders(Map arg1);

    void setHttpMethod(HttpMethodName arg1);

    void setParameters(Map arg1);

    void setResourcePath(String arg1);

    void setStreaming(boolean arg1);

    void setTimeOffset(int arg1);

    Request withParameter(String arg1, String arg2);

    Request withTimeOffset(int arg1);
}

