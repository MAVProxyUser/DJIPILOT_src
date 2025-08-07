package com.amazonaws;

import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.event.ProgressListener;
import com.amazonaws.metrics.RequestMetricCollector;

public abstract class AmazonWebServiceRequest implements Cloneable {
    private AmazonWebServiceRequest cloneSource;
    private AWSCredentials credentials;
    private ProgressListener generalProgressListener;
    private final RequestClientOptions requestClientOptions;
    private RequestMetricCollector requestMetricCollector;

    public AmazonWebServiceRequest() {
        this.requestClientOptions = new RequestClientOptions();
    }

    public AmazonWebServiceRequest clone() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    protected final AmazonWebServiceRequest copyBaseTo(AmazonWebServiceRequest amazonWebServiceRequest0) {
    }

    public AmazonWebServiceRequest getCloneRoot() {
    }

    public AmazonWebServiceRequest getCloneSource() {
    }

    public ProgressListener getGeneralProgressListener() {
    }

    public RequestClientOptions getRequestClientOptions() {
    }

    public AWSCredentials getRequestCredentials() {
    }

    public RequestMetricCollector getRequestMetricCollector() {
    }

    private void setCloneSource(AmazonWebServiceRequest amazonWebServiceRequest0) {
    }

    public void setGeneralProgressListener(ProgressListener progressListener0) {
    }

    public void setRequestCredentials(AWSCredentials aWSCredentials0) {
    }

    public void setRequestMetricCollector(RequestMetricCollector requestMetricCollector0) {
    }

    public AmazonWebServiceRequest withGeneralProgressListener(ProgressListener progressListener0) {
    }

    public AmazonWebServiceRequest withRequestMetricCollector(RequestMetricCollector requestMetricCollector0) {
    }
}

