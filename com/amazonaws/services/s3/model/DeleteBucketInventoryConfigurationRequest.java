package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class DeleteBucketInventoryConfigurationRequest extends AmazonWebServiceRequest implements Serializable {
    private String bucketName;
    private String id;

    public DeleteBucketInventoryConfigurationRequest() {
    }

    public DeleteBucketInventoryConfigurationRequest(String s, String s1) {
    }

    public String getBucketName() {
    }

    public String getId() {
    }

    public void setBucketName(String s) {
    }

    public void setId(String s) {
        this.id = s;
    }

    public DeleteBucketInventoryConfigurationRequest withBucketName(String s) {
        this.setBucketName(s);
        return this;
    }

    public DeleteBucketInventoryConfigurationRequest withId(String s) {
    }
}

