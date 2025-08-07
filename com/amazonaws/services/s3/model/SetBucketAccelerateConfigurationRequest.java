package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;

public class SetBucketAccelerateConfigurationRequest extends AmazonWebServiceRequest implements S3AccelerateUnsupported {
    private BucketAccelerateConfiguration accelerateConfiguration;
    private String bucketName;

    public SetBucketAccelerateConfigurationRequest(String s, BucketAccelerateConfiguration bucketAccelerateConfiguration0) {
    }

    public BucketAccelerateConfiguration getAccelerateConfiguration() {
    }

    public String getBucketName() {
    }

    public void setAccelerateConfiguration(BucketAccelerateConfiguration bucketAccelerateConfiguration0) {
    }

    public void setBucketName(String s) {
    }

    public SetBucketAccelerateConfigurationRequest withAccelerateConfiguration(BucketAccelerateConfiguration bucketAccelerateConfiguration0) {
    }

    public SetBucketAccelerateConfigurationRequest withBucketName(String s) {
        this.setBucketName(s);
        return this;
    }
}

