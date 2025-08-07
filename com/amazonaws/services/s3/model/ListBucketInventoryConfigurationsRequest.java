package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class ListBucketInventoryConfigurationsRequest extends AmazonWebServiceRequest implements Serializable {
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

    public ListBucketInventoryConfigurationsRequest withBucketName(String s) {
        this.setBucketName(s);
        return this;
    }

    public ListBucketInventoryConfigurationsRequest withContinuationToken(String s) {
    }
}

