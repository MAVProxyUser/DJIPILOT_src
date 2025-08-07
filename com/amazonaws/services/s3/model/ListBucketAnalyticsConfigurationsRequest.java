package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class ListBucketAnalyticsConfigurationsRequest extends AmazonWebServiceRequest implements Serializable {
    private String bucketName;
    private String continuationToken;

    public String getBucketName() {
    }

    public String getContinuationToken() {
    }

    public void setBucketName(String s) {
        this.bucketName = s;
    }

    public void setContinuationToken(String s) {
    }

    public ListBucketAnalyticsConfigurationsRequest withBucketName(String s) {
    }

    public ListBucketAnalyticsConfigurationsRequest withContinuationToken(String s) {
    }
}

