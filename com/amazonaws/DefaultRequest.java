package com.amazonaws;

import com.amazonaws.http.HttpMethodName;
import com.amazonaws.util.AWSRequestMetrics;
import java.io.InputStream;
import java.net.URI;
import java.util.Map;

public class DefaultRequest implements Request {
    private InputStream content;
    private URI endpoint;
    private final Map headers;
    private HttpMethodName httpMethod;
    private AWSRequestMetrics metrics;
    private final AmazonWebServiceRequest originalRequest;
    private final Map parameters;
    private String resourcePath;
    private String serviceName;
    private boolean streaming;
    private int timeOffset;

    public DefaultRequest(AmazonWebServiceRequest amazonWebServiceRequest0, String s) {
    }

    public DefaultRequest(String s) {
        this(null, s);
    }

    @Override  // com.amazonaws.Request
    public void addHeader(String s, String s1) {
        this.headers.put(s, s1);
    }

    @Override  // com.amazonaws.Request
    public void addParameter(String s, String s1) {
    }

    @Override  // com.amazonaws.Request
    public AWSRequestMetrics getAWSRequestMetrics() {
    }

    @Override  // com.amazonaws.Request
    public InputStream getContent() {
    }

    @Override  // com.amazonaws.Request
    public URI getEndpoint() {
        return this.endpoint;
    }

    @Override  // com.amazonaws.Request
    public Map getHeaders() {
    }

    @Override  // com.amazonaws.Request
    public HttpMethodName getHttpMethod() {
        return this.httpMethod;
    }

    @Override  // com.amazonaws.Request
    public AmazonWebServiceRequest getOriginalRequest() {
    }

    @Override  // com.amazonaws.Request
    public Map getParameters() {
    }

    @Override  // com.amazonaws.Request
    public String getResourcePath() {
    }

    @Override  // com.amazonaws.Request
    public String getServiceName() {
    }

    @Override  // com.amazonaws.Request
    public int getTimeOffset() {
        return this.timeOffset;
    }

    @Override  // com.amazonaws.Request
    public boolean isStreaming() {
    }

    @Override  // com.amazonaws.Request
    @Deprecated
    public void setAWSRequestMetrics(AWSRequestMetrics aWSRequestMetrics0) {
        if(this.metrics == null) {
            this.metrics = aWSRequestMetrics0;
            return;
        }
        throw new IllegalStateException("AWSRequestMetrics has already been set on this request");
    }

    @Override  // com.amazonaws.Request
    public void setContent(InputStream inputStream0) {
    }

    @Override  // com.amazonaws.Request
    public void setEndpoint(URI uRI0) {
    }

    @Override  // com.amazonaws.Request
    public void setHeaders(Map map0) {
        this.headers.clear();
        this.headers.putAll(map0);
    }

    @Override  // com.amazonaws.Request
    public void setHttpMethod(HttpMethodName httpMethodName0) {
        this.httpMethod = httpMethodName0;
    }

    @Override  // com.amazonaws.Request
    public void setParameters(Map map0) {
    }

    @Override  // com.amazonaws.Request
    public void setResourcePath(String s) {
    }

    @Override  // com.amazonaws.Request
    public void setStreaming(boolean z) {
    }

    @Override  // com.amazonaws.Request
    public void setTimeOffset(int v) {
    }

    @Override
    public String toString() {
    }

    @Override  // com.amazonaws.Request
    public Request withParameter(String s, String s1) {
    }

    @Override  // com.amazonaws.Request
    public Request withTimeOffset(int v) {
    }
}

