package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;

public class SetBucketWebsiteConfigurationRequest extends AmazonWebServiceRequest {
    private String bucketName;
    private BucketWebsiteConfiguration configuration;

    public SetBucketWebsiteConfigurationRequest(String s, BucketWebsiteConfiguration bucketWebsiteConfiguration0) {
        this.bucketName = s;
        this.configuration = bucketWebsiteConfiguration0;
    }

    public String getBucketName() {
        return this.bucketName;
    }

    public BucketWebsiteConfiguration getConfiguration() {
    }

    public void setBucketName(String s) {
        this.bucketName = s;
    }

    public void setConfiguration(BucketWebsiteConfiguration bucketWebsiteConfiguration0) {
    }

    public SetBucketWebsiteConfigurationRequest withBucketName(String s) {
    }

    public SetBucketWebsiteConfigurationRequest withConfiguration(BucketWebsiteConfiguration bucketWebsiteConfiguration0) {
    }
}

