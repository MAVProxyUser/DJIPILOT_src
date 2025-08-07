package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class ListBucketMetricsConfigurationsRequest extends AmazonWebServiceRequest implements Serializable {
    private String bucketName;
    private String continuationToken;

    public String getBucketName() {
    }

    public String getContinuationToken() {
    }

    public void setBucketName(String s) {
    }

    public void setContinuationToken(String s) {
    }

    public ListBucketMetricsConfigurationsRequest withBucketName(String s) {
    }

    public ListBucketMetricsConfigurationsRequest withContinuationToken(String s) {
    }
}

