package com.amazonaws.services.s3.model;

import com.amazonaws.AmazonWebServiceRequest;

public class SetBucketCrossOriginConfigurationRequest extends AmazonWebServiceRequest {
    private String bucketName;
    private BucketCrossOriginConfiguration crossOriginConfiguration;

    public SetBucketCrossOriginConfigurationRequest(String s, BucketCrossOriginConfiguration bucketCrossOriginConfiguration0) {
    }

    public String getBucketName() {
    }

    public BucketCrossOriginConfiguration getCrossOriginConfiguration() {
    }

    public void setBucketName(String s) {
    }

    public void setCrossOriginConfiguration(BucketCrossOriginConfiguration bucketCrossOriginConfiguration0) {
    }

    public SetBucketCrossOriginConfigurationRequest withBucketName(String s) {
    }

    public SetBucketCrossOriginConfigurationRequest withCrossOriginConfiguration(BucketCrossOriginConfiguration bucketCrossOriginConfiguration0) {
    }
}

