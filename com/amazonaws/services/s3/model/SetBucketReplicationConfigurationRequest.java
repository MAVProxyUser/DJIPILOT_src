package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;

public class SetBucketReplicationConfigurationRequest extends AmazonWebServiceRequest {
    private String bucketName;
    private BucketReplicationConfiguration replicationConfiguration;

    public SetBucketReplicationConfigurationRequest() {
    }

    public SetBucketReplicationConfigurationRequest(String s, BucketReplicationConfiguration bucketReplicationConfiguration0) {
        this.bucketName = s;
        this.replicationConfiguration = bucketReplicationConfiguration0;
    }

    public String getBucketName() {
    }

    public BucketReplicationConfiguration getReplicationConfiguration() {
    }

    public void setBucketName(String s) {
    }

    public void setReplicationConfiguration(BucketReplicationConfiguration bucketReplicationConfiguration0) {
    }

    public SetBucketReplicationConfigurationRequest withBucketName(String s) {
    }

    public SetBucketReplicationConfigurationRequest withReplicationConfiguration(BucketReplicationConfiguration bucketReplicationConfiguration0) {
    }
}

