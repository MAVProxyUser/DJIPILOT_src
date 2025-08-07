package com.amazonaws.http;

import com.amazonaws.AmazonWebServiceClient;
import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.Signer;
import com.amazonaws.util.AWSRequestMetrics;
import com.amazonaws.util.AWSRequestMetricsFullSupport;
import java.net.URI;
import java.util.List;

public class ExecutionContext {
    private final AmazonWebServiceClient awsClient;
    private final AWSRequestMetrics awsRequestMetrics;
    private String contextUserAgent;
    private AWSCredentials credentials;
    private final List requestHandler2s;

    public ExecutionContext() {
    }

    public ExecutionContext(List list0, boolean z, AmazonWebServiceClient amazonWebServiceClient0) {
        this.requestHandler2s = list0;
        AWSRequestMetrics aWSRequestMetrics0 = z ? new AWSRequestMetricsFullSupport() : new AWSRequestMetrics();
        this.awsRequestMetrics = aWSRequestMetrics0;
        this.awsClient = amazonWebServiceClient0;
    }

    public ExecutionContext(boolean z) {
    }

    public AWSRequestMetrics getAwsRequestMetrics() {
    }

    public String getContextUserAgent() {
    }

    public AWSCredentials getCredentials() {
    }

    public List getRequestHandler2s() {
    }

    public Signer getSignerByURI(URI uRI0) {
    }

    public void setContextUserAgent(String s) {
    }

    public void setCredentials(AWSCredentials aWSCredentials0) {
    }

    public void setSigner(Signer signer0) {
    }
}

