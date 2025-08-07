package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class GetBucketMetricsConfigurationRequest extends AmazonWebServiceRequest implements Serializable {
    private String bucketName;
    private String id;

    public GetBucketMetricsConfigurationRequest() {
    }

    public GetBucketMetricsConfigurationRequest(String s, String s1) {
        this.bucketName = s;
        this.id = s1;
    }

    public String getBucketName() {
    }

    public String getId() {
    }

    public void setBucketName(String s) {
    }

    public void setId(String s) {
    }

    public GetBucketMetricsConfigurationRequest withBucketName(String s) {
    }

    public GetBucketMetricsConfigurationRequest withId(String s) {
    }
}

