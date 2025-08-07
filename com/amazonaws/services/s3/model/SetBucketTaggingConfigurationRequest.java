package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;

public class SetBucketTaggingConfigurationRequest extends AmazonWebServiceRequest {
    private String bucketName;
    private BucketTaggingConfiguration taggingConfiguration;

    public SetBucketTaggingConfigurationRequest(String s, BucketTaggingConfiguration bucketTaggingConfiguration0) {
    }

    public String getBucketName() {
    }

    public BucketTaggingConfiguration getTaggingConfiguration() {
    }

    public void setBucketName(String s) {
    }

    public void setTaggingConfiguration(BucketTaggingConfiguration bucketTaggingConfiguration0) {
        this.taggingConfiguration = bucketTaggingConfiguration0;
    }

    public SetBucketTaggingConfigurationRequest withBucketName(String s) {
    }

    public SetBucketTaggingConfigurationRequest withTaggingConfiguration(BucketTaggingConfiguration bucketTaggingConfiguration0) {
    }
}

