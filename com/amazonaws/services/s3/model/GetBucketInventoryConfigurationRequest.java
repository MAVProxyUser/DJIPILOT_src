package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class GetBucketInventoryConfigurationRequest extends AmazonWebServiceRequest implements Serializable {
    private String bucketName;
    private String id;

    public GetBucketInventoryConfigurationRequest() {
    }

    public GetBucketInventoryConfigurationRequest(String s, String s1) {
    }

    public String getBucketName() {
    }

    public String getId() {
    }

    public void setBucketName(String s) {
    }

    public void setId(String s) {
    }

    public GetBucketInventoryConfigurationRequest withBucketName(String s) {
        this.setBucketName(s);
        return this;
    }

    public GetBucketInventoryConfigurationRequest withId(String s) {
        this.setId(s);
        return this;
    }
}

