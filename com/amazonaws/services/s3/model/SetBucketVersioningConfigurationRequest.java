package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;

public class SetBucketVersioningConfigurationRequest extends AmazonWebServiceRequest {
    private String bucketName;
    private MultiFactorAuthentication mfa;
    private BucketVersioningConfiguration versioningConfiguration;

    public SetBucketVersioningConfigurationRequest(String s, BucketVersioningConfiguration bucketVersioningConfiguration0) {
    }

    public SetBucketVersioningConfigurationRequest(String s, BucketVersioningConfiguration bucketVersioningConfiguration0, MultiFactorAuthentication multiFactorAuthentication0) {
    }

    public String getBucketName() {
    }

    public MultiFactorAuthentication getMfa() {
    }

    public BucketVersioningConfiguration getVersioningConfiguration() {
    }

    public void setBucketName(String s) {
    }

    public void setMfa(MultiFactorAuthentication multiFactorAuthentication0) {
    }

    public void setVersioningConfiguration(BucketVersioningConfiguration bucketVersioningConfiguration0) {
    }

    public SetBucketVersioningConfigurationRequest withBucketName(String s) {
    }

    public SetBucketVersioningConfigurationRequest withMfa(MultiFactorAuthentication multiFactorAuthentication0) {
    }

    public SetBucketVersioningConfigurationRequest withVersioningConfiguration(BucketVersioningConfiguration bucketVersioningConfiguration0) {
    }
}

