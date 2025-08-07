package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;

public class SetBucketLoggingConfigurationRequest extends AmazonWebServiceRequest {
    private String bucketName;
    private BucketLoggingConfiguration loggingConfiguration;

    public SetBucketLoggingConfigurationRequest(String s, BucketLoggingConfiguration bucketLoggingConfiguration0) {
    }

    public String getBucketName() {
    }

    public BucketLoggingConfiguration getLoggingConfiguration() {
        return this.loggingConfiguration;
    }

    public void setBucketName(String s) {
    }

    public void setLoggingConfiguration(BucketLoggingConfiguration bucketLoggingConfiguration0) {
        this.loggingConfiguration = bucketLoggingConfiguration0;
    }

    public SetBucketLoggingConfigurationRequest withBucketName(String s) {
        this.setBucketName(s);
        return this;
    }

    public SetBucketLoggingConfigurationRequest withLoggingConfiguration(BucketLoggingConfiguration bucketLoggingConfiguration0) {
        this.setLoggingConfiguration(bucketLoggingConfiguration0);
        return this;
    }
}

