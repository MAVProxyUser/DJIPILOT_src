package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;

public class SetBucketLifecycleConfigurationRequest extends AmazonWebServiceRequest {
    private String bucketName;
    private BucketLifecycleConfiguration lifecycleConfiguration;

    public SetBucketLifecycleConfigurationRequest(String s, BucketLifecycleConfiguration bucketLifecycleConfiguration0) {
        this.bucketName = s;
        this.lifecycleConfiguration = bucketLifecycleConfiguration0;
    }

    public String getBucketName() {
    }

    public BucketLifecycleConfiguration getLifecycleConfiguration() {
    }

    public void setBucketName(String s) {
    }

    public void setLifecycleConfiguration(BucketLifecycleConfiguration bucketLifecycleConfiguration0) {
    }

    public SetBucketLifecycleConfigurationRequest withBucketName(String s) {
    }

    public SetBucketLifecycleConfigurationRequest withLifecycleConfiguration(BucketLifecycleConfiguration bucketLifecycleConfiguration0) {
    }
}

