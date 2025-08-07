package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class DeleteBucketMetricsConfigurationRequest extends AmazonWebServiceRequest implements Serializable {
    private String bucketName;
    private String id;

    public DeleteBucketMetricsConfigurationRequest() {
    }

    public DeleteBucketMetricsConfigurationRequest(String s, String s1) {
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public String getId() {
    }

    public void setBucketName(String s) {
    }

    public void setId(String s) {
    }

    public DeleteBucketMetricsConfigurationRequest withBucketName(String s) {
    }

    public DeleteBucketMetricsConfigurationRequest withId(String s) {
    }
}

